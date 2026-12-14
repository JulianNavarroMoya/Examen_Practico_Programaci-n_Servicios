# Ejercicio 3: Agenda telefónica remota en memoria

Cliente y servidor TCP para gestionar una agenda de contactos (nombre y teléfono) guardada en memoria en el servidor. El servidor escucha en el puerto 5150 y arranca con los contactos `Ana: 600111222` y `Luis: 600333444`.

## Cómo ejecutarse

1. Lanzar el `Ejercicio_3.AgendaServer` y dejarlo funcionando.
2. Lanzar el `Ejercicio_3.AgendaClient`.

Cuando lanzas el Ejercicio_3.AgendaServer El servidor muestra:

```
AgendaServer TCP escuchando en puerto 5150
```

Cuando lanzas el Ejercicio_3.AgendaClient El cliente muestra los comandos disponibles y espera a que se escriba uno:

```
Comandos: ADD <Nombre> <Telefono> | SEARCH <Nombre> | LIST | EXIT
LIST
Servidor -> Ana: 600111222; Luis: 600333444
ADD Julián 000000000
Servidor -> OK_GUARDADO
LIST
Servidor -> Ana: 600111222; Luis: 600333444; Julián: 000000000
SEARCH Julián
Servidor -> TELEFONO: 000000000
EXIT
Servidor -> ADIOS
```

## Protocolo

```
ADD <nombre> <telefono>  ->  OK_GUARDADO
SEARCH <nombre>          ->  TELEFONO: <numero> | NO_ENCONTRADO
LIST                     ->  <nombre>: <telefono>; ... | AGENDA_VACIA
EXIT                     ->  ADIOS (y el servidor cierra la conexión)
```

Si el comando no existe o le faltan parámetros, el servidor responde `ERROR`.

## Estructura de clases

- `AgendaServer`: `ServerSocket` en el puerto 5150, agenda en un `ConcurrentHashMap` y bucle `accept()` que atiende a un cliente cada vez.
- `AgendaClient`: `Socket` contra `localhost:5150`, muestra los comandos, lee la línea del teclado, la envía y muestra la respuesta.

## Notas

- No he controlado las mayusculas ni minusuculas así que es importante que el usuario escriba los comandos y los nombres correctamente.
- El orden de los contactos en `LIST` no es fijo, porque `ConcurrentHashMap` no garantiza orden.
- El servidor atiende a un cliente cada vez, como el ejemplo de los apuntes; no se crean hilos por cliente.
- Los sockets y los flujos se cierran con try-with-resources.