# Ahorcado Mini-Juego

Aplicación sencilla del juego del ahorcado desarrollada en **Kotlin** y **Jetpack Compose** para la asignatura de Diseño de Interfaces.

## Funcionamiento

- **Pantalla de inicio:** muestra el título de la aplicación y un botón **Nueva partida** para entrar en la pantalla del juego.
- **Pantalla de juego:**
    - Selecciona una palabra al azar de una lista predefinida al iniciar la partida.
    - Muestra cada letra oculta con un guion bajo (`_`).
    - Permite introducir letras una a una y muestra las correctas en su posición, evitando errores si se repite una letra.
    - Incluye un botón **Volver** para regresar al menú principal.

## Estructura del proyecto

```text
pp/src/
├── main/java/com/example/ahorcado/
│   ├── MainActiavity.kt                  # Punto de entrada de la app
│   ├── logica/
│   │   └── LogicaJuego.kt               # Lista de palabras, selección aleatoria y formato
│   └── ui/
│       ├── AhorcadoApp.kt               # Navegación entre pantallas (inicio y juego)
│       ├── PantallaInicio.kt            # Menú principal
│       ├── PantallaJuego.kt             # Juego
│       └── componentes/
│           └── CasillaLetra.kt          # Componente reutilizable 
└── test/java/com/example/ahorcado/
    └── LogicaJuegoTest.kt               # Pruebas unitarias con JUnit 4