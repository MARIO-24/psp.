package com.tecnosolutions.dao;

import com.tecnosolutions.model.usuario;
import com.tecnosolutions.util.conexionbd;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class usuariodao {

    public usuario login(String username, String password) {

        String sql = "SELECT * FROM usuarios WHERE username = ? AND password = ?";

        try (Connection conn = conexionbd.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new usuario(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("rol")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}