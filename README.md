# Padrón de Nacimientos (JavaFX + Maven)

CRUD de escritorio para actas de nacimiento. Base de datos: `ArrayList`.

## Ejecutar
    mvn clean javafx:run

Requiere JDK 17+ y Maven.

## Estructura
- model: Persona (abstracta), Padre, Madre, RecienNacido, ActaNacimiento
- repository: Repositorio<T> (interfaz), ActaRepositorio (ArrayList)
- controller: ActaController (validaciones y lógica)
- view: MainApp (JavaFX)
