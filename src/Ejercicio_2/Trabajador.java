package Ejercicio_2;

public class Trabajador implements Runnable { // creación del tabajador //

    private int numero;
    private Impresora impresora;

    public Trabajador(int numero, Impresora impresora) {
        this.numero = numero;
        this.impresora = impresora;
    }

    public void run() {
        String nombre = "Empleado-" + numero;

        impresora.imprimirDocumento(nombre, "Doc_Empleado_" + numero + "_1.pdf");
        impresora.imprimirDocumento(nombre, "Doc_Empleado_" + numero + "_2.pdf");
    }
}
