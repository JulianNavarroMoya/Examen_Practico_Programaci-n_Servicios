package Ejercicio_2;

public class Main {

    public static void main(String[] args) {
        Impresora impresora = new Impresora();
        int numeroTrabajadores = 5; // Creo 5 hilos //
        Thread[] hilos = new Thread[numeroTrabajadores];

        for (int i = 1; i <= numeroTrabajadores; i++) {
            hilos[i - 1] = new Thread(new Trabajador(i, impresora));
            hilos[i - 1].start();
        }

        try {
            // El main espera a que terminen los cinco trabajadores //
            for (int i = 0; i < numeroTrabajadores; i++) {
                hilos[i].join();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Todos los trabajos de impresión han finalizado.");
    }
}
