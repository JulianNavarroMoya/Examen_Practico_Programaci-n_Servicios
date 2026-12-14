package Ejercicio_1;

public class ConversorBinario implements Runnable {

    private int numero;
    private String resultado;

    public ConversorBinario(int numero) {
        this.numero = numero;
    }

    public void run() {
        int cociente = numero;
        String binario = "";

        // Divisiones sucesivas entre 2: el resto se coloca a la izquierda
        while (cociente > 0) {
            int resto = cociente % 2;
            binario = resto + binario;
            cociente = cociente / 2;
        }

        // Si el número es 0, el bucle no llega a ejecutarse
        if (binario.equals("")) {
            binario = "0";
        }

        resultado = binario;
    }

    public String getResultado() {
        return resultado;
    }
}
