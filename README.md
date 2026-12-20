# Kata 7: Patrón Command

Autora: Sofía Rivero Perea

## 1. Objetivo de la entrega

En esta kata he desarrollado una aplicación de consola que permite ejecutar operaciones matemáticas mediante el patrón Command.

He encapsulado cada operación en una clase independiente y utilizado un registro para identificarla por su nombre. De esta forma, puedo añadir nuevas operaciones sin modificar el mecanismo que las ejecuta.

## 2. Cómo compilar y ejecutar

1. Abrir el proyecto Maven en IntelliJ IDEA.
2. Configurar JDK 21 o superior y cargar las dependencias con Load Maven Changes.
3. En el panel Maven, seleccionar Lifecycle y ejecutar compile.
4. Ejecutar el método main de Main.java.
5. Escribir la operación y sus parámetros en la consola.

Por ejemplo:

```text
Escribe una operación y sus parámetros:
factorial 5
Resultado: 120
```

Para realizar otra operación, vuelvo a ejecutar Main.

## 3. Dependencias y versión de JDK

| Tecnología | Versión | Uso |
| --- | --- | --- |
| Java | 21 o superior | Compilación y ejecución. |
| Maven | - | Gestión del proyecto y las dependencias. |
| JUnit Jupiter | 5.11.4 | Pruebas automatizadas. |

## 4. Estructura de la entrega y clases principales

He organizado el código en `src/main/java`, dentro del paquete `software.ulpgc.katas`.

| Clase o interfaz | Responsabilidad |
| --- | --- |
| `Command` | Define el contrato común de las operaciones. |
| `Arguments` | Valida la cantidad, el tipo y el rango de los parámetros. |
| `FactorialCommand` | Calcula el factorial de un número. |
| `FibonacciCommand` | Calcula los términos de la serie de Fibonacci. |
| `MediaCommand` | Calcula la media de dos números. |
| `CommandRegistry` | Registra y busca las operaciones por su nombre. |
| `CommandExecutor` | Localiza y ejecuta la operación solicitada. |
| `UnknownCommandException` | Identifica las operaciones desconocidas. |
| `ConsoleAdapter` | Interpreta la entrada y muestra el resultado o el error. |
| `Main` | Configura el registro y arranca la aplicación. |

Las operaciones no dependen de la consola. Para cambiar la interfaz de usuario, implementaría otro adaptador que utilizase el mismo ejecutor.

## 5. Operaciones disponibles

| Operación | Parámetros | Ejemplo | Resultado |
| --- | --- | --- | --- |
| factorial | Un entero entre 0 y 20. | `factorial 5` | 120 |
| fibonacci | Un entero entre 0 y 47. | `fibonacci 8` | [0, 1, 1, 2, 3, 5, 8, 13] |
| media | Dos enteros entre -1000000 y 1000000. | `media 4 6` | 5.0 |

## 6. Primera repetición

En la primera repetición he implementado inicialmente factorial y Fibonacci. Después he añadido la operación de cálculo de la media para comprobar que puedo ampliar el registro sin modificar las operaciones existentes ni el ejecutor.

El código de esta repetición está disponible en la rama [develop_one](https://github.com/SofiaRivero333/kata7/tree/develop_one).


## 7. Evidencias de verificación y pruebas realizadas

### Comprobación de las operaciones

| Entrada | Resultado esperado |
| --- | --- |
| `factorial 5` | Resultado: 120 |
| `factorial 0` | Resultado: 1 |
| `fibonacci 8` | Resultado: [0, 1, 1, 2, 3, 5, 8, 13] |
| `media 4 6` | Resultado: 5.0 |
| `factorial abc` | Entrada inválida: El parámetro 1 debe ser un entero. |
| `factorial 21` | Entrada inválida: El parámetro 1 debe estar entre 0 y 20. |
| `factorial` | Entrada inválida: Número de parámetros esperado: 1. |
| `desconocido 5` | Operación desconocida: desconocido |

### Pruebas automatizadas

He incorporado dos clases de prueba en `src/test/java`:

- `CommandTest`: comprueba los cálculos, los límites y los parámetros inválidos.
- `ConsoleAdapterTest`: comprueba la ejecución de comandos, la gestión de errores y la incorporación de nuevas operaciones.

Las pruebas se ejecutan desde Maven, seleccionando Lifecycle y test.

El resultado esperado es:

```text
Tests run: 13, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```
