# Juego Buscaminas - Examen Práctico POO

## Descripción del proyecto

Proyecto desarrollado para la asignatura de Programación Orientada a Objetos de la Universidad Politécnica Salesiana.

El proyecto consiste en el desarrollo del juego Buscaminas mediante una aplicación de consola en Java, aplicando los principios de la Programación Orientada a Objetos, el patrón MVC, técnicas de programación limpia, excepciones personalizadas, persistencia de datos y pruebas unitarias con JUnit 5.

## Objetivos

- Aplicar los principios de la Programación Orientada a Objetos.
- Implementar la lógica del juego Buscaminas.
- Separar las responsabilidades mediante el patrón MVC.
- Aplicar técnicas de programación limpia y principios SOLID.
- Implementar el manejo de excepciones personalizadas.
- Almacenar y recuperar partidas mediante serialización.
- Validar el funcionamiento del programa mediante pruebas automatizadas.
- Utilizar Git y GitHub para el desarrollo colaborativo.

## Funcionalidades

El sistema permite:

- Crear partidas con un tablero de 10 x 10 casillas.
- Distribuir aleatoriamente 10 minas en el tablero.
- Registrar el nombre del jugador.
- Descubrir casillas mediante coordenadas.
- Mostrar la cantidad de minas adyacentes.
- Descubrir automáticamente casillas vacías mediante recursividad.
- Marcar y desmarcar posibles minas.
- Validar las coordenadas ingresadas.
- Detectar las condiciones de victoria y derrota.
- Guardar y recuperar partidas.
- Manejar errores durante la ejecución del programa.

## Tecnologías utilizadas

- Java.
- Eclipse IDE.
- JUnit 5.
- Git y GitHub.
- UMLet para el diagrama de clases
- Serialización de objetos para la persistencia de datos.

## Estructura del proyecto

El código fuente se encuentra dentro de la carpeta `src`, organizado en los siguientes paquetes:

- `poo.examenpractico.modelo`: clases y lógica del juego.
- `poo.examenpractico.vista`: presentación de información y lectura de datos mediante consola.
- `poo.examenpractico.controlador`: gestión de las operaciones y del flujo de ejecución.
- `poo.examenpractico.persistencia`: almacenamiento y recuperación de partidas.
- `poo.examenpractico.excepciones`: excepciones personalizadas.
- `poo.examenpractico`: clase principal del programa.

El proyecto también contiene una carpeta `test` destinada a las pruebas automatizadas.

## Principios de Programación Orientada a Objetos

Durante el desarrollo se aplicaron los cuatro pilares de la Programación Orientada a Objetos:

- **Abstracción:** utilización de la clase abstracta Casilla y las interfaces Descubrible y ServicioJuego.

- **Encapsulamiento:** protección de los atributos mediante modificadores de acceso y métodos públicos para consultar la información.

- **Herencia:** implementación de las clases CasillaMina, CasillaVacia y CasillaNumerica a partir de la clase Casilla.

- **Polimorfismo:** implementación de diferentes comportamientos según el tipo de casilla y utilización de diferentes implementaciones de ServicioJuego.

También se utilizaron relaciones de asociación, composición y dependencia entre las clases del proyecto.

## Patrón Modelo-Vista-Controlador (MVC)

El proyecto utiliza el patrón MVC para separar las responsabilidades del sistema.

- Modelo: contiene las reglas del juego, la generación del tablero, las casillas y el estado de la partida.
- Vista: presenta los menús, el tablero y los mensajes mediante consola.
- Controlador: coordina las acciones del jugador y la comunicación entre el modelo y la vista.

También se utilizaron paquetes independientes para el manejo de excepciones y la persistencia de datos.

Esta organización facilita el mantenimiento, las pruebas y la modificación del código.

## Principios SOLID

Durante el desarrollo se aplicaron los siguientes principios:

- **SRP - Responsabilidad única:** separación de las responsabilidades entre las clases del modelo, la vista, el controlador y la persistencia.

- **OCP - Abierto/Cerrado:** la jerarquía de Casilla permite incorporar nuevos comportamientos mediante subclases, reutilizando las características comunes.

- **LSP - Sustitución de Liskov:** los diferentes tipos de casillas pueden utilizarse mediante referencias de la clase Casilla, respetando su contrato.

- **DIP - Inversión de dependencias:** el controlador recibe la interfaz ServicioJuego mediante su constructor, evitando depender directamente de una implementación concreta del servicio.

## Técnicas de programación limpia

Se aplicó principalmente la técnica KISS, buscando que el código sea sencillo, comprensible y fácil de mantener.

También se utilizaron las siguientes técnicas:

- DRY: reutilización de métodos y eliminación de código duplicado.
- Uso de nombres descriptivos para clases, atributos y métodos.
- División de métodos según sus responsabilidades.
- Encapsulamiento de atributos.
- Manejo adecuado de excepciones.
- Refactorización del código.

Durante la integración del proyecto se eliminaron clases provisionales y funcionalidades redundantes, aprovechando las implementaciones definitivas del modelo.

## Manejo de excepciones

Se implementó una jerarquía de excepciones personalizadas a partir de la clase BuscaminasException.

Las excepciones utilizadas son:

- CoordenadaInvalidaException: identifica coordenadas incorrectas o fuera del tablero.
- CasillaYaDescubiertaException: controla los intentos de descubrir o marcar casillas previamente descubiertas.
- CasillaMarcadaException: impide descubrir una casilla mientras se encuentre marcada.
- JuegoTerminadoException: controla los intentos de realizar acciones en una partida finalizada.
- PersistenciaException: identifica errores durante el guardado o la recuperación de partidas.

El controlador captura las excepciones y comunica los errores al usuario sin interrumpir inesperadamente la ejecución del programa.

## Persistencia de datos

La clase GestorPartida permite almacenar y recuperar partidas mediante la serialización de objetos de Java.

La información se almacena en un archivo binario denominado `partida.dat`.

El archivo conserva:

- Información del jugador.
- Distribución de las minas.
- Casillas descubiertas.
- Casillas marcadas.
- Cantidad de jugadas realizadas.
- Estado de la partida.

Para realizar estas operaciones se utilizan ObjectOutputStream y ObjectInputStream.

La clase ServicioJuegoReal permite integrar la persistencia con el controlador.

## Diagrama UML

Se elaboró un diagrama de clases UML que representa la estructura del proyecto, incluyendo sus clases, atributos, métodos, interfaces y relaciones.

El diagrama permite visualizar la organización del sistema y la aplicación de los principios de la Programación Orientada a Objetos.

## Instalación y ejecución

Para ejecutar el proyecto es necesario tener Java y Eclipse IDE instalados.

1. Clonar o descargar el repositorio.
2. Importar el proyecto Java en Eclipse IDE.
3. Verificar la configuración del JDK y la biblioteca JUnit 5.
4. Abrir la clase Main.java del paquete `poo.examenpractico`.
5. Ejecutar mediante la opción Run As > Java Application.

## Menú principal

Al ejecutar el programa se muestran las siguientes opciones:

```
BUSCAMINAS

1. Nueva partida
2. Cargar partida
0. Salir
```

Al seleccionar una nueva partida, el programa solicita el nombre del jugador y genera un tablero con las minas distribuidas aleatoriamente.

## Menú de juego

Durante una partida se presentan las siguientes opciones:

```
OPCIONES DE JUEGO

1. Descubrir casilla
2. Marcar / desmarcar casilla
3. Guardar partida
0. Salir
```

Las coordenadas se ingresan utilizando una letra y un número, por ejemplo, A5, B3 o J10.

### Símbolos del tablero

- `#`: casilla cubierta.
- `M`: casilla marcada.
- `X`: mina.
- `V`: casilla vacía descubierta.
- `1-8`: cantidad de minas adyacentes.

El jugador gana al descubrir todas las casillas que no contienen minas y pierde al descubrir una mina.

Para conservar el progreso de una partida se debe seleccionar la opción 3 antes de salir. La partida guardada puede recuperarse mediante la opción 2 del menú principal.

## Pruebas unitarias

Se implementaron pruebas automatizadas utilizando JUnit 5, considerando casos normales, casos límite y casos excepcionales.

Las pruebas comprueban:

- Creación y validación de objetos.
- Generación del tablero y distribución de minas.
- Conversión y validación de coordenadas.
- Descubrimiento y expansión de casillas.
- Marcado y desmarcado de casillas.
- Condiciones de victoria y derrota.
- Manejo de excepciones.
- Guardado y recuperación de partidas.
- Funcionamiento del controlador.

Durante las etapas iniciales del desarrollo también se aplicó la metodología TDD mediante el ciclo Red-Green-Refactor.

### Resultados de las pruebas

- Pruebas ejecutadas: 76.
- Pruebas satisfactorias: 76.
- Errores: 0.
- Fallos: 0.

### Ejecución de pruebas

Para ejecutar las pruebas:

1. Seleccionar el proyecto en Eclipse IDE.
2. Dar clic derecho.
3. Seleccionar Run As > JUnit Test.
4. Revisar los resultados de las pruebas.

También es posible ejecutar individualmente las clases de prueba.

## Control de versiones

Se utilizó Git y GitHub para gestionar el desarrollo colaborativo del proyecto.

Los cambios se realizaron mediante diferentes commits que documentan las etapas de implementación, integración, refactorización y pruebas del programa.

## Integrantes

- Nikolás Espinosa.
- Willingtong Meza.
- Jordy Gilse.
- Johnny Cabrera.

## Información académica

- Carrera: Ingeniería en Software.
- Asignatura: Programación Orientada a Objetos.
- Docente: Ing. Gustavo Navas Ruilova.
- Universidad Politécnica Salesiana.
- Actividad: Examen Práctico.
- Fecha de entrega: 03/12/2026.
