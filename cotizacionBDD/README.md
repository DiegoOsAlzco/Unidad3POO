# Proyecto Cotización (POO) - Diego Osuna Alapizco - 25050382

## Cómo correrlo en NetBeans
1. Crear la tabla: ejecutar `sql/cotizacion.sql` en MySQL Workbench (esquema `sistemas`).
2. En `CotizacionDb.java` cambiar `user` y `password` de la URL por los de tu MySQL.
3. File > Open Project > abrir esta carpeta (usa Maven, descarga solo mysql-connector-j 9.5.0 y jcalendar 1.4).
4. Clic derecho al proyecto > Clean and Build.
5. Ejecutar `frmPrincipal` (Run File). Menú Archivo > Cotización.
6. Probar: Nuevo, Limpiar, Cancelar y Cerrar.
7. Para ver/editar la ventana con el mouse: doble clic en `jdlCotizacion.java` > pestaña **Design** (usa `jdlCotizacion.form`).

Si tu paquete no se llama `com.mycompany.cotizacionbdd`, cambia la primera línea `package ...;` de cada archivo.

## Commits sugeridos (uno por tarea)
1. Agrega diagrama de clases UML
2. Agrega clase Cotizacion con atributos, constructores, get y set
3. Agrega métodos de cálculo en Cotizacion
4. Agrega dependencia mysql-connector-j en pom.xml
5. Agrega interfaz dbMetodos
6. Agrega clase CotizacionDb con conexión (abrir y cerrar)
7. Agrega método insertar
8. Agrega método actualizar
9. Agrega métodos habilitar y deshabilitar
10. Agrega script SQL de la tabla cotizacion
11. Agrega ventana jdlCotizacion con componentes Swing
12. Agrega dependencia jcalendar (JDateChooser)
13-19. Agrega métodos limpiar, habilitar, deshabilitar, validar, llenarObjeto, mostrarDatos y mostrarMensaje
20. Configura constructor de la ventana
21-24. Agrega botones Limpiar, Cancelar, Cerrar y Nuevo
Extra: Agrega opción Cotización al menú (frmPrincipal)

## Subir a GitHub
    git config --global user.name "Diego Osuna Alapizco"
    git init
    git add .
    git commit -m "Primer commit"
    git branch -M main
    git remote add origin https://github.com/TU_USUARIO/TU_REPO.git
    git push -u origin main
