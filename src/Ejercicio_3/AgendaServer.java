package Ejercicio_3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class AgendaServer {

    private static final int PUERTO = 5150;

    public static void main(String[] args) {
        ConcurrentHashMap<String, String> agenda = new ConcurrentHashMap<>();
        agenda.put("Ana", "600111222");
        agenda.put("Luis", "600333444");

        try (ServerSocket servidor = new ServerSocket(PUERTO)) {
            System.out.println("AgendaServer TCP escuchando en puerto " + servidor.getLocalPort());

            // Atiende a un cliente cada vez //
            while (true) {
                try (Socket cliente = servidor.accept();
                     BufferedReader entrada = new BufferedReader(new InputStreamReader(cliente.getInputStream()));
                     PrintWriter salida = new PrintWriter(cliente.getOutputStream(), true)) {
                    atenderCliente(entrada, salida, agenda);
                } catch (IOException e) {
                    System.err.println("Error al atender al cliente: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.err.println("Error en el servidor: " + e.getMessage());
        }
    }

    private static void atenderCliente(BufferedReader entrada, PrintWriter salida,
                                       ConcurrentHashMap<String, String> agenda) throws IOException {
        boolean conectado = true;

        while (conectado) {
            String linea = entrada.readLine();

            if (linea == null) {
                // El cliente ha cerrado la conexión //
                conectado = false;
            } else {
                String[] partes = linea.split(" ");
                String comando = partes[0];

                if (comando.equals("ADD") && partes.length == 3) { // Comando ADD //
                    agenda.put(partes[1], partes[2]);
                    salida.println("OK_GUARDADO");
                } else if (comando.equals("SEARCH") && partes.length == 2) { // Comando SEARCH //
                    String telefono = agenda.get(partes[1]);

                    if (telefono == null) {
                        salida.println("NO_ENCONTRADO");
                    } else {
                        salida.println("TELEFONO: " + telefono);
                    }
                } else if (comando.equals("LIST") && partes.length == 1) { // comando LIST //
                    salida.println(listarAgenda(agenda));
                } else if (comando.equals("EXIT") && partes.length == 1) { // cierra conexion con Cliente //
                    salida.println("ADIOS");
                    conectado = false;
                } else {
                    salida.println("ERROR");
                }
            }
        }
    }

    // Entro en la memoria de la lista para ver si existen cotatos almacenados, si no existen devuelve AGENDA_VACIA //
    private static String listarAgenda(ConcurrentHashMap<String, String> agenda) {
        String lista = "";

        for (Map.Entry<String, String> contacto : agenda.entrySet()) {
            if (!lista.equals("")) {
                lista = lista + "; ";
            }
            lista = lista + contacto.getKey() + ": " + contacto.getValue();
        }

        if (lista.equals("")) {
            return "AGENDA_VACIA";
        }

        return lista;
    }
}
