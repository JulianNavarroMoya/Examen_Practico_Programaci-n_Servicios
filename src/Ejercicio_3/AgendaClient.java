package Ejercicio_3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class AgendaClient {

    private static final String SERVIDOR = "localhost";
    private static final int PUERTO = 5150;

    public static void main(String[] args) {
        // Abre la conexión y prepara los flujos de entrada y salida //
        try (Socket socket = new Socket(SERVIDOR, PUERTO);
             BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in))) {

            System.out.println("Comandos: ADD <Nombre> <Telefono> | SEARCH <Nombre> | LIST | EXIT"); // Menú con los comandos que admite el servidor //

            boolean salir = false;

            // Repite hasta que el usuario escriba EXIT o el servidor cierre la conexión
            while (!salir) {
                String comando = teclado.readLine();

                if (comando == null) {
                    salir = true;
                } else {
                    // Envía el comando y espera la respuesta del servidor
                    salida.println(comando);
                    String respuesta = entrada.readLine();

                    if (respuesta == null) {
                        System.out.println("El servidor ha cerrado la conexión.");
                        salir = true;
                    } else {
                        System.out.println("Servidor -> " + respuesta);

                        // El servidor responde ADIOS cuando se pide EXIT
                        if (respuesta.equals("ADIOS")) {
                            salir = true;
                        }
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error de conexión: " + e.getMessage());
        }
    }
}
