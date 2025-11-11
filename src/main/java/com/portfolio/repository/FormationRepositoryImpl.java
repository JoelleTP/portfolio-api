package com.portfolio.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import com.portfolio.DatabaseConnection;
import com.portfolio.entity.Formation;

public class FormationRepositoryImpl {
    public List<Formation> getAllFormations() {
        Connection conn = null;
        List<Formation> formations = new ArrayList<>();
        try {
            DataSource dataSource = DatabaseConnection.getSingleDataSourceInstance();
            conn = dataSource.getConnection();

            PreparedStatement statement = conn.prepareStatement("SELECT * FROM formation");
            ResultSet rs = statement.executeQuery();

            while (rs.next()) {
                Formation formation = new Formation();
                formation.setId(rs.getInt("id"));
                formation.setYear(rs.getString("year"));
                formation.setTitleFr(rs.getString("title_fr"));
                formation.setTitleEn(rs.getString("title_en"));
                formation.setDescriptionFr(rs.getString("description_fr"));
                formation.setDescriptionEn(rs.getString("description_en"));
                formations.add(formation);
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
        return formations;
    }

    public void updateFormation(int id, Formation formation) {
        Connection conn = null;
        formation.setId(id);
        try {
            DataSource dataSource = DatabaseConnection.getSingleDataSourceInstance();
            conn = dataSource.getConnection();

            PreparedStatement statement = conn.prepareStatement(
                    "UPDATE formation SET \"year\"=?, title_fr=?, title_en=?, description_fr=?, description_en=? WHERE id=?");
            statement.setString(1, formation.getYear());
            statement.setString(2, formation.getTitleFr());
            statement.setString(3, formation.getTitleEn());
            statement.setString(4, formation.getDescriptionFr());
            statement.setString(5, formation.getDescriptionEn());
            statement.setInt(6, formation.getId());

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

    public void createFormation(Formation formation) {
        Connection conn = null;
        try {
            DataSource dataSource = DatabaseConnection.getSingleDataSourceInstance();
            conn = dataSource.getConnection();

            PreparedStatement statement = conn.prepareStatement(
                    "INSERT INTO formation (year, title_fr, title_en, description_fr, description_en) VALUES (?, ?, ?, ?, ?)");
            statement.setString(1, formation.getYear());
            statement.setString(2, formation.getTitleFr());
            statement.setString(3, formation.getTitleEn());
            statement.setString(4, formation.getDescriptionFr());
            statement.setString(5, formation.getDescriptionEn());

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

    public void deleteFormation(int id) {
        Connection conn = null;
        try {
            DataSource dataSource = DatabaseConnection.getSingleDataSourceInstance();
            conn = dataSource.getConnection();

            PreparedStatement statement = conn.prepareStatement("DELETE FROM formation WHERE id=?");
            statement.setInt(1, id);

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
}