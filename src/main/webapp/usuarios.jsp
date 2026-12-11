<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Smart Meal — Gestión de Usuarios (Servlets &amp; JSP)</title>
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
            <span>Smart Meal — Gestión de Usuarios</span>
        </div>
        <nav class="nav-links">
            <a href="${pageContext.request.contextPath}/index.jsp">Inicio</a>
            <a href="${pageContext.request.contextPath}/usuarios" class="active">Gestión de Usuarios</a>
        </nav>
    </header>

    <main class="container">
        <!-- MENSAJES DINAMICOS DESDE EL SERVLET (JSP / JSTL) -->
        <c:if test="${not empty mensajeExito}">
            <div class="alert alert-success" role="status">${mensajeExito}</div>
        </c:if>
        <c:if test="${not empty mensajeError}">
            <div class="alert alert-error" role="alert">${mensajeError}</div>
        </c:if>

        <!-- SECCION 1: FORMULARIO HTML CON METODO POST (CREAR / ACTUALIZAR) -->
        <section class="card">
            <div class="section-head">
                <h2>
                    <c:choose>
                        <c:when test="${not empty usuarioEditar}">Editar Perfil Biométrico (ID #${usuarioEditar.idUsuario})</c:when>
                        <c:otherwise>Registrar Nuevo Usuario en Smart Meal</c:otherwise>
                    </c:choose>
                </h2>
                <span class="badge">Envío por HTTP POST → UsuarioServlet.doPost()</span>
            </div>

            <form action="${pageContext.request.contextPath}/usuarios" method="POST" class="form-grid">
                <input type="hidden" name="idUsuario" value="${usuarioEditar.idUsuario}" />

                <div class="form-group">
                    <label for="nombre">Nombre completo *</label>
                    <input id="nombre" name="nombre" type="text" required
                           value="${usuarioEditar.nombre}" placeholder="Ej. Pedro Pablo Rivas" />
                </div>

                <div class="form-group">
                    <label for="email">Correo electrónico *</label>
                    <input id="email" name="email" type="email" required
                           value="${usuarioEditar.email}" placeholder="usuario@smartmeal.co" />
                </div>

                <div class="form-group">
                    <label for="contrasena">Contraseña *</label>
                    <input id="contrasena" name="contrasena" type="password" required
                           value="${not empty usuarioEditar ? usuarioEditar.contrasena : 'SmartMeal2026'}" />
                </div>

                <div class="form-group">
                    <label for="fechaNacimiento">Fecha de nacimiento *</label>
                    <input id="fechaNacimiento" name="fechaNacimiento" type="date" required
                           value="${usuarioEditar.fechaNacimiento}" />
                </div>

                <div class="form-group">
                    <label for="pesoKg">Peso corporal (kg) *</label>
                    <input id="pesoKg" name="pesoKg" type="number" step="0.1" min="30" max="250" required
                           value="${usuarioEditar.pesoKg}" placeholder="95.0" />
                </div>

                <div class="form-group">
                    <label for="alturaCm">Estatura (cm) *</label>
                    <input id="alturaCm" name="alturaCm" type="number" min="100" max="230" required
                           value="${usuarioEditar.alturaCm}" placeholder="184" />
                </div>

                <div class="form-group form-span-2">
                    <label for="objetivo">Objetivo nutricional *</label>
                    <select id="objetivo" name="objetivo" required>
                        <option value="Pérdida de peso" ${usuarioEditar.objetivo == 'Pérdida de peso' ? 'selected' : ''}>Pérdida de peso</option>
                        <option value="Mantenimiento" ${usuarioEditar.objetivo == 'Mantenimiento' ? 'selected' : ''}>Mantenimiento</option>
                        <option value="Ganancia muscular" ${usuarioEditar.objetivo == 'Ganancia muscular' ? 'selected' : ''}>Ganancia muscular</option>
                    </select>
                </div>

                <div class="form-actions form-span-2">
                    <button type="submit" class="btn btn-primary">
                        <c:choose>
                            <c:when test="${not empty usuarioEditar}">Guardar Cambios (POST)</c:when>
                            <c:otherwise>Registrar Usuario (POST)</c:otherwise>
                        </c:choose>
                    </button>
                    <c:if test="${not empty usuarioEditar}">
                        <a href="${pageContext.request.contextPath}/usuarios" class="btn btn-outline">Cancelar Edición</a>
                    </c:if>
                </div>
            </form>
        </section>

        <!-- SECCION 2: BUSQUEDA POR GET Y TABLA DINAMICA JSP -->
        <section class="card">
            <div class="section-head">
                <h2>Usuarios Registrados en MySQL</h2>
                <span class="badge badge-blue">Consulta por HTTP GET → UsuarioServlet.doGet()</span>
            </div>

            <form action="${pageContext.request.contextPath}/usuarios" method="GET" class="search-bar">
                <input type="text" name="busqueda" value="${busquedaActual}"
                       placeholder="Filtrar por nombre o correo electrónico (parámetro GET)..." />
                <button type="submit" class="btn btn-primary">Buscar (GET)</button>
                <a href="${pageContext.request.contextPath}/usuarios" class="btn btn-outline">Ver Todos</a>
            </form>

            <div class="table-wrap">
                <table>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Nombre</th>
                            <th>Correo Electrónico</th>
                            <th>Nacimiento</th>
                            <th>Peso (kg)</th>
                            <th>Altura (cm)</th>
                            <th>IMC</th>
                            <th>Objetivo</th>
                            <th>Acciones (GET)</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:choose>
                            <c:when test="${empty listaUsuarios}">
                                <tr>
                                    <td colspan="9" class="empty-cell">No se encontraron usuarios registrados con ese criterio.</td>
                                </tr>
                            </c:when>
                            <c:otherwise>
                                <c:forEach var="u" items="${listaUsuarios}">
                                    <tr>
                                        <td><strong>#${u.idUsuario}</strong></td>
                                        <td>${u.nombre}</td>
                                        <td>${u.email}</td>
                                        <td>${u.fechaNacimiento}</td>
                                        <td>${u.pesoKg} kg</td>
                                        <td>${u.alturaCm} cm</td>
                                        <td><span class="badge">${u.imc}</span></td>
                                        <td>${u.objetivo}</td>
                                        <td class="actions-cell">
                                            <a class="btn-tag btn-edit"
                                               href="${pageContext.request.contextPath}/usuarios?accion=editar&id=${u.idUsuario}">
                                               Editar
                                            </a>
                                            <a class="btn-tag btn-del"
                                               href="${pageContext.request.contextPath}/usuarios?accion=eliminar&id=${u.idUsuario}"
                                               onclick="return confirm('¿Seguro que deseas eliminar al usuario ${u.nombre}?');">
                                               Eliminar
                                            </a>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </c:otherwise>
                        </c:choose>
                    </tbody>
                </table>
            </div>
        </section>
    </main>

    <footer class="footer">
        <p>Smart Meal · Proyecto Formativo ADSO (Ficha 3336129) · Pedro Pablo Rivas Arboleda</p>
    </footer>
</body>
</html>
