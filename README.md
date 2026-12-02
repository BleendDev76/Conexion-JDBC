# Conexión JDBC — Librería

CRUD de libros sobre MySQL usando JDBC puro, sin ORM. Proyecto de escritorio con
interfaz Swing: lista los libros de la base, agrega, edita y elimina registros.

> **Sobre el `.env`:** este repositorio incluye el archivo `.env` **a propósito**. Las
> credenciales son genéricas (`root` / `Informatica.25`) y solo sirven para un MySQL
> local de práctica. En un proyecto real el `.env` va en `.gitignore` y las credenciales
> nunca se suben.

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

`ConexionDB` resuelve cada valor en este orden:

1. Variable de entorno del sistema (`DB_URL`, `DB_USER`, `DB_PASSWORD`).
2. Clave del archivo `.env` en el directorio de trabajo.
3. Valor por defecto en el código.

El `.env` del repo trae los valores de práctica:

```env
DB_URL=jdbc:mysql://localhost:3306/libreria
DB_USER=root
DB_PASSWORD=Informatica.25
```

Si tu MySQL local usa otra clave, edita el `.env` o define la variable de entorno:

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
