package com.ep.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Docente
 */
public class Conexion {
    private static Connection con;
    private static final String URL = "jdbc:mysql://localhost:3306/bdproducto";
    private static final String USER = "root";
    private static final String PASS = "";

    public static Connection getConexion() {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            con = DriverManager.getConnection(URL, USER, PASS);
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Error de Conexion: "+e);
        }
        return con;
    }
}