package com.smartmeal.dao;

import com.smartmeal.config.ConexionBD;
import com.smartmeal.model.Usuario;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Capa de Acceso a Datos (DAO) para ejecutar operaciones CRUD sobre la tabla USUARIO.
 * Utiliza consultas parametrizadas (PreparedStatement) para prevenir inyeccion SQL.
 *
 * @author Pedro Pablo Rivas Arboleda
 * @version 1.0
 */
public class UsuarioDAO {

    /**
     * Inserta un nuevo usuario en la base de datos.
     */
    public boolean insertarUsuario(Usuario usuario) {
        String sql = "INSERT INTO USUARIO (nombre, email, contrasena, fecha_nacimiento, peso_kg, altura_cm, objetivo) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getEmail());
            ps.setString(3, usuario.getContrasena());
            ps.setDate(4, Date.valueOf(usuario.getFechaNacimiento()));
            ps.setDouble(5, usuario.getPesoKg());
            ps.setInt(6, usuario.getAlturaCm());
            ps.setString(7, usuario.getObjetivo());

            int filas = ps.executeUpdate();
            if (filas > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        usuario.setIdUsuario(rs.getInt(1));
                    }
                }
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Error en insertarUsuario: " + e.getMessage());
        }
        return false;
    }

    /**
     * Lista todos los usuarios ordenados del mas reciente al mas antiguo.
     */
    public List<Usuario> listarUsuarios() {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT id_usuario, nombre, email, contrasena, fecha_nacimiento, peso_kg, altura_cm, objetivo "
                   + "FROM USUARIO ORDER BY id_usuario DESC";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearUsuario(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error en listarUsuarios: " + e.getMessage());
        }
        return lista;
    }

    /**
     * Filtra usuarios por nombre o correo electronico (usado en peticiones GET de busqueda).
     */
    public List<Usuario> buscarUsuariosPorCriterio(String criterio) {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT id_usuario, nombre, email, contrasena, fecha_nacimiento, peso_kg, altura_cm, objetivo "
                   + "FROM USUARIO WHERE nombre LIKE ? OR email LIKE ? ORDER BY id_usuario DESC";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String patron = "%" + criterio.trim() + "%";
            ps.setString(1, patron);
            ps.setString(2, patron);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearUsuario(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error en buscarUsuariosPorCriterio: " + e.getMessage());
        }
        return lista;
    }

    /**
     * Obtiene un usuario especifico por su ID primario.
     */
    public Usuario buscarPorId(int idUsuario) {
        String sql = "SELECT id_usuario, nombre, email, contrasena, fecha_nacimiento, peso_kg, altura_cm, objetivo "
                   + "FROM USUARIO WHERE id_usuario = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearUsuario(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error en buscarPorId: " + e.getMessage());
        }
        return null;
    }

    /**
     * Actualiza los datos completos de un usuario existente (usado en peticiones POST de edicion).
     */
    public boolean actualizarUsuario(Usuario usuario) {
        String sql = "UPDATE USUARIO SET nombre = ?, email = ?, fecha_nacimiento = ?, peso_kg = ?, altura_cm = ?, objetivo = ? "
                   + "WHERE id_usuario = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getEmail());
            ps.setDate(3, Date.valueOf(usuario.getFechaNacimiento()));
            ps.setDouble(4, usuario.getPesoKg());
            ps.setInt(5, usuario.getAlturaCm());
            ps.setString(6, usuario.getObjetivo());
            ps.setInt(7, usuario.getIdUsuario());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error en actualizarUsuario: " + e.getMessage());
        }
        return false;
    }

    /**
     * Elimina un usuario segun su identificador.
     */
    public boolean eliminarUsuario(int idUsuario) {
        String sql = "DELETE FROM USUARIO WHERE id_usuario = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error en eliminarUsuario: " + e.getMessage());
        }
        return false;
    }

    private Usuario mapearUsuario(ResultSet rs) throws SQLException {
        return new Usuario(
                rs.getInt("id_usuario"),
                rs.getString("nombre"),
                rs.getString("email"),
                rs.getString("contrasena"),
                rs.getDate("fecha_nacimiento").toLocalDate(),
                rs.getDouble("peso_kg"),
                rs.getInt("altura_cm"),
                rs.getString("objetivo")
        );
    }
}
