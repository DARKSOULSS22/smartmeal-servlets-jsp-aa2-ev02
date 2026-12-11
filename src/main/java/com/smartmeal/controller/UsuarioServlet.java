package com.smartmeal.controller;

import com.smartmeal.dao.UsuarioDAO;
import com.smartmeal.model.Usuario;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

/**
 * Controlador Servlet encargado de procesar las peticiones HTTP GET y POST
 * del modulo de Usuarios en Smart Meal y despachar los resultados hacia las vistas JSP.
 *
 * @author Pedro Pablo Rivas Arboleda
 * @version 1.0
 */
@WebServlet(name = "UsuarioServlet", urlPatterns = {"/usuarios"})
public class UsuarioServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    /**
     * Procesa peticiones HTTP GET:
     * - Listar todos los usuarios registrados.
     * - Filtrar usuarios mediante el parametro 'busqueda'.
     * - Cargar un usuario en el formulario para edicion ('accion=editar&id=...').
     * - Eliminar un usuario por ID ('accion=eliminar&id=...').
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String accion = request.getParameter("accion");
        String busqueda = request.getParameter("busqueda");

        if ("editar".equalsIgnoreCase(accion)) {
            int id = Integer.parseInt(request.getParameter("id"));
            Usuario usuarioEditar = usuarioDAO.buscarPorId(id);
            request.setAttribute("usuarioEditar", usuarioEditar);
        } else if ("eliminar".equalsIgnoreCase(accion)) {
            int id = Integer.parseInt(request.getParameter("id"));
            boolean eliminado = usuarioDAO.eliminarUsuario(id);
            if (eliminado) {
                request.setAttribute("mensajeExito", "Usuario con ID " + id + " eliminado correctamente (Metodo GET).");
            } else {
                request.setAttribute("mensajeError", "No se pudo eliminar el usuario con ID " + id + ".");
            }
        }

        List<Usuario> listaUsuarios;
        if (busqueda != null && !busqueda.trim().isEmpty()) {
            listaUsuarios = usuarioDAO.buscarUsuariosPorCriterio(busqueda);
            request.setAttribute("busquedaActual", busqueda.trim());
        } else {
            listaUsuarios = usuarioDAO.listarUsuarios();
        }

        request.setAttribute("listaUsuarios", listaUsuarios);
        request.getRequestDispatcher("/usuarios.jsp").forward(request, response);
    }

    /**
     * Procesa peticiones HTTP POST provenientes de los formularios HTML:
     * - Registro de un nuevo usuario (cuando 'idUsuario' esta vacio).
     * - Actualizacion de un usuario existente (cuando 'idUsuario' contiene un ID valido).
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String idParam = request.getParameter("idUsuario");
        String nombre = request.getParameter("nombre");
        String email = request.getParameter("email");
        String contrasena = request.getParameter("contrasena");
        LocalDate fechaNacimiento = LocalDate.parse(request.getParameter("fechaNacimiento"));
        double pesoKg = Double.parseDouble(request.getParameter("pesoKg"));
        int alturaCm = Integer.parseInt(request.getParameter("alturaCm"));
        String objetivo = request.getParameter("objetivo");

        if (idParam == null || idParam.trim().isEmpty()) {
            // OPERACION CREATE (POST)
            Usuario nuevo = new Usuario(nombre, email, contrasena, fechaNacimiento, pesoKg, alturaCm, objetivo);
            boolean registrado = usuarioDAO.insertarUsuario(nuevo);

            if (registrado) {
                request.setAttribute("mensajeExito",
                        "Usuario '" + nombre + "' registrado exitosamente mediante formulario POST (ID asignado: "
                        + nuevo.getIdUsuario() + ").");
            } else {
                request.setAttribute("mensajeError",
                        "Error al registrar el usuario. Verifique que el correo electronico no este duplicado.");
            }
        } else {
            // OPERACION UPDATE (POST)
            int idUsuario = Integer.parseInt(idParam);
            Usuario actualizado = new Usuario(idUsuario, nombre, email, contrasena, fechaNacimiento, pesoKg, alturaCm, objetivo);
            boolean ok = usuarioDAO.actualizarUsuario(actualizado);

            if (ok) {
                request.setAttribute("mensajeExito",
                        "Perfil biométrico de '" + nombre + "' (ID " + idUsuario + ") actualizado mediante POST.");
            } else {
                request.setAttribute("mensajeError",
                        "No fue posible actualizar los datos del usuario ID " + idUsuario + ".");
            }
        }

        List<Usuario> listaUsuarios = usuarioDAO.listarUsuarios();
        request.setAttribute("listaUsuarios", listaUsuarios);
        request.getRequestDispatcher("/usuarios.jsp").forward(request, response);
    }
}
