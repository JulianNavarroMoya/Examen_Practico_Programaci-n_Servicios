package Ejercicio_1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {

    public static void main(String[] args) {
        try (BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in))) {
            System.out.print("Introduce el número que desea convertir a binario: ");
            String linea = teclado.readLine();
            int numero = Integer.parseInt(linea);

            ConversorBinario conversor = new ConversorBinario(numero);
            Thread hilo = new Thread(conversor);
            hilo.start();

            // El main espera a que el hilo termine la conversión
            hilo.join();

            System.out.println("El número " + numero + " en binario es " + conversor.getResultado());
        } catch (IOException e) {
            System.err.println("Error al leer del teclado: " + e.getMessage());
        } catch (InterruptedException e) {
            // Restaura el flag de interrupción del hilo main
            Thread.currentThread().interrupt();
        }
    }
}
