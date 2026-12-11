<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Smart Meal — Inicio (Servlets &amp; JSP)</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css" />
</head>
<body>
    <header class="topbar">
        <div class="topbar-brand">
            <svg width="34" height="34" viewBox="0 0 64 64" fill="none" aria-hidden="true">
                <path d="M12 32H52C52 43.0457 43.0457 52 32 52C20.9543 52 12 43.0457 12 32Z" stroke="#2E7D32" stroke-width="5" stroke-linejoin="round"/>
                <path d="M27 32C26 21 33 14 44 14C44 25 37 32 27 32Z" stroke="#2E7D32" stroke-width="5" stroke-linejoin="round"/>
                <path d="M27 32L36 22" stroke="#2E7D32" stroke-width="5" stroke-linecap="round"/>
            </svg>
            <span>Smart Meal — Módulo Web Java (Servlets &amp; JSP)</span>
        </div>
        <nav class="nav-links">
            <a href="${pageContext.request.contextPath}/index.jsp" class="active">Inicio</a>
            <a href="${pageContext.request.contextPath}/usuarios">Gestión de Usuarios (CRUD)</a>
        </nav>
    </header>

    <main class="container">
        <section class="hero-card">
            <span class="badge">Evidencia GA7-220501096-AA2-EV02 · SENA ADSO</span>
            <h1>Plataforma Nutricional Inteligente — Smart Meal</h1>
            <p>
                Módulo web codificado bajo arquitectura <strong>MVC (Modelo - Vista - Controlador)</strong>
                utilizando <strong>Java Servlets</strong> (métodos <code>GET</code> y <code>POST</code>),
                páginas dinámicas <strong>JSP / JSTL</strong>, formularios <strong>HTML5</strong> y conexión
                <strong>JDBC</strong> hacia MySQL.
            </p>
            <div class="hero-actions">
                <a href="${pageContext.request.contextPath}/usuarios" class="btn btn-primary">
                    Ingresar al Módulo de Usuarios (doGet / doPost) →
                </a>
            </div>
        </section>

        <section class="grid-3">
            <article class="card">
                <h3>1. Formularios HTML5 + POST</h3>
                <p>Captura validada de datos biométricos (peso, estatura, fecha de nacimiento y objetivo) enviados por <code>method="POST"</code> al Servlet.</p>
            </article>
            <article class="card">
                <h3>2. Consultas y Filtros + GET</h3>
                <p>Búsqueda en tiempo real por nombre o correo, carga de registros para edición y eliminación mediante parámetros URL en <code>doGet()</code>.</p>
            </article>
            <article class="card">
                <h3>3. Vistas Dinámicas JSP</h3>
                <p>Renderizado dinámico en el servidor con etiquetas JSTL (<code>&lt;c:forEach&gt;</code>, <code>&lt;c:if&gt;</code>) y cálculo automático de IMC.</p>
            </article>
        </section>
    </main>

    <footer class="footer">
        <p>Aprendiz: Pedro Pablo Rivas Arboleda | Ficha: 3336129 | Programa: Análisis y Desarrollo de Software (ADSO)</p>
    </footer>
</body>
</html>
