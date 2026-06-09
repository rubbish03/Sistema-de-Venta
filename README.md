# Sistema de Venta en Java

Proyecto de punto de venta desarrollado en Java Swing con base de datos MySQL.

Proyecto realizado en el año 2022.

## Contenido

- `Archivos fuente/`: codigo fuente del sistema.
- `Archivos fuente/base de datos/sis_java.sql`: script para crear la base de datos.
- `Archivos fuente/librerias/`: librerias necesarias para compilar el proyecto.
- `Archivo ejecutable/`: version ejecutable del sistema.
- `Manual de usuario.pdf`: guia de uso.
- `Manual técnico.pdf`: documentacion tecnica.

## Tecnologias

- Java
- Java Swing
- MySQL / MariaDB
- NetBeans

## Configuracion de base de datos

El sistema usa por defecto la base de datos `sis_java` en `localhost:3306` con usuario `root` y password vacio.

Tambien se puede configurar con variables de entorno:

```bash
DB_HOST=localhost
DB_PORT=3306
DB_NAME=sis_java
DB_USER=root
DB_PASSWORD=
DB_TIMEZONE=UTC
```

Para iniciar, importa el archivo `Archivos fuente/base de datos/sis_java.sql` en MySQL o MariaDB.
