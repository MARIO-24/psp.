package com.tecnosolutions.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class conexionbd {

    private static final String URL =
        "jdbc:mysql://localhost:3306/tecnosolutions?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "roblox";

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (Exception e) {
            System.out.println("ERROR DE CONEXIÓN A MySQL");
            e.printStackTrace();
            return null; 
        }
    }
}
