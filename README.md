# Conexión JDBC — Librería

CRUD de libros sobre MySQL usando JDBC puro, sin ORM. Proyecto de escritorio con
interfaz Swing: lista los libros de la base, agrega, edita y elimina registros.

## Qué muestra

- Conexión a MySQL con `DriverManager`.
- Separación en capas: `modelo`, `controlador` (conexión y servicio) y `vista`.
- `PreparedStatement` para todas las operaciones (sin concatenar SQL).
- Interfaz Swing que consume el servicio.

## Requisitos

- JDK 21 o superior
- MySQL 8
- Driver `mysql-connector-j` en el classpath

## Base de datos

```sql
CREATE DATABASE libreria;
USE libreria;

CREATE TABLE libro (
    id     INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(200) NOT NULL,
    precio INT NOT NULL
);
```

## Configuración

La conexión se lee de variables de entorno, con valores por defecto para desarrollo
local:

| Variable | Valor por defecto |
|---|---|
| `DB_URL` | `jdbc:mysql://localhost:3306/libreria` |
| `DB_USER` | `root` |
| `DB_PASSWORD` | *(vacío)* |

```bash
export DB_PASSWORD=tu_clave
```

## Ejecutar

Con NetBeans: abrir el proyecto, agregar el conector MySQL a las librerías y ejecutar
`VistaLibreria`.

Por consola:

```bash
javac -cp mysql-connector-j-9.5.0.jar -d out src/modelo/*.java src/controlador/*.java src/vista/*.java
java -cp "out;mysql-connector-j-9.5.0.jar" vista.VistaLibreria
```

## Estructura

```
src/
├── modelo/
│   └── Libro.java
├── controlador/
│   ├── ConexionDB.java
│   └── Servicio.java
└── vista/
    └── VistaLibreria.java
```
