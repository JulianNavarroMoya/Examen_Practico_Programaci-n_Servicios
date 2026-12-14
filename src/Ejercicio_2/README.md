# Ejercicio 2: Impresora compartida con monitores

Cinco trabajadores envían dos documentos cada uno a una única impresora. La impresora usa un método `synchronized` con `wait()` y `notifyAll()` para que solo se imprima un documento a la vez.

## Cómo ejecutarse

Lanzar el `main` de la clase `Ejercicio_2.Main`. No hay entradas por teclado. El orden de los empleados no es fijo varia en cada ejecución.


#### Ejemplo de salida

```
Empleado-2 imprimiendo Doc_Empleado_2_1.pdf...
Fin de impresión: Doc_Empleado_2_1.pdf (Empleado-2)
Empleado-2 imprimiendo Doc_Empleado_2_2.pdf...
Fin de impresión: Doc_Empleado_2_2.pdf (Empleado-2)
...
Todos los trabajos de impresión han finalizado.
```

## Estructura de clases

- `Impresora`: atributo `ocupada` y método `synchronized imprimirDocumento`, que espera con un bucle `while` y `wait()`, simula la impresión con `sleep(700)` y avisa con `notifyAll()`.
- `Trabajador`: implementa `Runnable`; envía `Doc_Empleado_N_1.pdf` y `Doc_Empleado_N_2.pdf` a la impresora compartida.
- `Main`: crea la impresora y cinco trabajadores, los arranca, espera con `join()` y muestra el mensaje final.

## Notas

- El `sleep` está dentro del método `synchronized` para que la impresora siga ocupada mientras imprime.
- El bucle `while` alrededor de `wait()` vuelve a comprobar la condición antes de imprimir.

