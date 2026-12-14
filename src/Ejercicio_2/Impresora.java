package Ejercicio_2;

public class Impresora {

    private boolean ocupada = false;

    public synchronized void imprimirDocumento(String usuario, String documento) {
        // Espera mientras la impresora esté ocupada //
        while (ocupada) {
            try {
                wait();
            } catch (InterruptedException e) {
                // Con esto deja de esperar //
                Thread.currentThread().interrupt();
                return;
            }
        }

        ocupada = true;
        System.out.println(usuario + " imprimiendo " + documento + "..."); // mensaje que lanzo cuano el hilo está ocupado //

        try {
            Thread.sleep(700);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Fin de impresión: " + documento + " (" + usuario + ")");
        ocupada = false;
        notifyAll(); // Aviso al resto de hilos //
    }
}
