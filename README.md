# ListaDeVuelos
Ejercicio practico 2

Este proyecto permite filtrar una lista de vuelos según un rango de fechas utilizando `LocalDate`, streams y manejo de excepciones en Java.

## Funcionalidad

## Filtrado de vuelos por fecha:

    -Se puede filtrar la lista de vuelos por fecha de salida (fecha1 y fecha2).
      Si fecha1 es nula, no se aplica límite inferior.
      Si fecha2 es nula, no se aplica límite superior.
  
    -Validación de fechas:
      Si fecha1 es posterior a fecha2, se lanza una excepción (IllegalArgumentException) y se muestra un mensaje de error.
      
    - Ordena los resultados por fecha de salida
      Los vuelos se ordenan por fecha de salida de manera ascendente utilizando Comparator.comparing.
      
    - Maneja errores mediante `try/catch`
  
    - Impresión de resultados:
      Los vuelos filtrados y ordenados se imprimen en consola.

## Requisitos

    -Java 17 o superior (por uso de toList() en Streams y LocalDate). 
    -Una lista de objetos entities (vuelos) en utils.vuelos.
    -La clase entities debe tener al menos el método:

## Como usar

  -Configurar fechas:
    Puedes modificar las variables fecha1 y fecha2 en Main.java para definir el rango de fechas(Si alguna fecha es null, se ignora ese límite):
  
    LocalDate fecha1 = LocalDate.of(2025, 11, 1); // Fecha de inicio
    LocalDate fecha2 = LocalDate.of(2025, 11, 30); // Fecha de fin
    


