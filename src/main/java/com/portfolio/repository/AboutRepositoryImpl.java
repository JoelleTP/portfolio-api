package com.portfolio.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;
import com.portfolio.DatabaseConnection;
import com.portfolio.entity.About;

public class AboutRepositoryImpl {
    public void updateAbout(int id, About about) {
        Connection conn = null;
        about.setId(id);
        try {
            DataSource dataSource = DatabaseConnection.getSingleDataSourceInstance();
            conn = dataSource.getConnection();

            PreparedStatement statement = conn.prepareStatement(
                    "UPDATE about SET description_fr=?, description_en=?, opening_fr=?, opening_en=? WHERE id=?");
            statement.setString(1, about.getDescriptionFr());
            statement.setString(2, about.getDescriptionEn());
            statement.setString(3, about.getOpeningFr());
            statement.setString(4, about.getOpeningEn());
            statement.setInt(5, about.getId());

            statement.executeUpdate();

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
    }

    public List<About> getAllAbouts() {
        Connection conn = null;
        List<About> abouts = new ArrayList<>();
        try {
            DataSource dataSource = DatabaseConnection.getSingleDataSourceInstance();
            conn = dataSource.getConnection();

            PreparedStatement statement = conn.prepareStatement("SELECT * FROM about");
            ResultSet rs = statement.executeQuery();

            while (rs.next()) {
                About about = new About();
                about.setId(rs.getInt("id"));
                about.setDescriptionFr(rs.getString("description_fr"));
                about.setDescriptionEn(rs.getString("description_en"));
                about.setOpeningFr(rs.getString("opening_fr"));
                about.setOpeningEn(rs.getString("opening_en"));
                abouts.add(about);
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
        return abouts;
    }
}
