# Ejercicio 1: Conversión concurrente de decimal a binario

Pide un número decimal por teclado y lo convierte a binario en un hilo distinto del principal. El `main` espera con `join()` y muestra el resultado.

## Cómo ejecutarse

Lanzar el `main` de la clase `Ejercicio_1.Main`. Por consola:

```
Introduce el número que desea convertir a binario: 255
El número 255 en binario es 11111111
```

## Estructura de clases

- `ConversorBinario`: implementa `Runnable`. Guarda el número y el resultado; `run()` hace la conversión con divisiones y restos entre 2.
- `Main`: lee el número, crea y arranca el hilo, espera con `join()` y muestra el resultado.

## Notas

- La conversión usa divisiones sucesivas (`%` y `/`).
- El número se lee con `Integer.parseInt()`.
- El bucle cero 0 se trata porque no llega a ejecutarse y el resultado sería una cadena vacía.
