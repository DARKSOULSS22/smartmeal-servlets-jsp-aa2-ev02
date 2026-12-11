package com.smartmeal.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase de configuracion encargada de gestionar la conexion JDBC con MySQL
 * para la aplicacion web Smart Meal.
 *
 * @author Pedro Pablo Rivas Arboleda
 * @version 1.0
 */
public class ConexionBD {

    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String URL = "jdbc:mysql://localhost:3306/smart_meal?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    private ConexionBD() {
        // Evita instanciacion directa
    }

    /**
     * Carga el driver JDBC de MySQL y retorna una conexion activa.
     *
     * @return Objeto {@link Connection} conectado a la base de datos smart_meal.
     * @throws SQLException Si ocurre un error al conectar con el servidor MySQL.
     */
    public static Connection obtenerConexion() throws SQLException {
        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            throw new SQLException("No se encontro el driver JDBC de MySQL: " + e.getMessage(), e);
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
