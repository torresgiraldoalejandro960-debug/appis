package com.carmanu.JDBC.Db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    

    public static final String URL = "jdbc:mysql://localhost:3306/cursos_db";
    public static final String USER = "root";
    public static final String PASSWORD = "";

    public static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(URL,USER, PASSWORD);
    }
}
