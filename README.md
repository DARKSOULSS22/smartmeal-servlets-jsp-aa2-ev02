# Smart Meal — Módulos de Software Codificados y Probados (Servlets + JSP)

**Aprendiz:** Pedro Pablo Rivas Arboleda  
**Ficha:** 3336129  
**Programa:** Análisis y Desarrollo de Software (ADSO) — SENA  
**Evidencia:** `GA7-220501096-AA2-EV02`  

## Arquitectura y Cumplimiento de Requerimientos

- **Patrón MVC en Java Web (Maven WAR)**:
  - `com.smartmeal.config.ConexionBD`: Conexión JDBC con MySQL (`smart_meal`).
  - `com.smartmeal.model.Usuario`: Entidad JavaBean con cálculo de IMC.
  - `com.smartmeal.dao.UsuarioDAO`: Operaciones CRUD parametrizadas (`PreparedStatement`).
  - `com.smartmeal.controller.UsuarioServlet`: Controlador `@WebServlet("/usuarios")` que implementa **`doGet`** (listar, filtrar por búsqueda, cargar edición, eliminar) y **`doPost`** (registrar y actualizar usuarios).
  - `webapp/index.jsp` y `webapp/usuarios.jsp`: Vistas dinámicas JSP con JSTL (`<c:forEach>`, `<c:if>`, `<c:choose>`) y formularios HTML5 `GET` y `POST`.

## Despliegue en Apache NetBeans / Tomcat

1. Ejecutar `database/smart_meal.sql` en MySQL Workbench o phpMyAdmin.
2. Abrir `PEDROPABLORIVAS_AA2_EV02_Proyecto_Web` en Apache NetBeans IDE como proyecto Maven Web.
3. Ejecutar en servidor Apache Tomcat 9 (o GlassFish) y navegar a `http://localhost:8080/SmartMealWeb/`.
