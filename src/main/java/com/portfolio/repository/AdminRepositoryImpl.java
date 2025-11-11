package com.portfolio.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.sql.DataSource;

import com.portfolio.DatabaseConnection;
import com.portfolio.entity.Admin;

public class AdminRepositoryImpl {
    public Admin checkAdmin(String username, String password) {
        Connection conn = null;
        Admin admin = null;
        try {
            DataSource dataSource = DatabaseConnection.getSingleDataSourceInstance();
            conn = dataSource.getConnection();
            PreparedStatement statement = conn.prepareStatement(
                    "SELECT * FROM admin WHERE username = ? AND password_hash = crypt(?, password_hash)");
            statement.setString(1, username);
            statement.setString(2, password);
            ResultSet rs = statement.executeQuery();

            if (rs.next()) {
                admin = new Admin();
                admin.setId(rs.getInt("id"));
                admin.setUsername(rs.getString("username"));
                admin.setPasswordHash(rs.getString("password_hash"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return admin;
    }
}
