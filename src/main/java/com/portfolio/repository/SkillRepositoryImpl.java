package com.portfolio.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import com.portfolio.DatabaseConnection;
import com.portfolio.entity.Skill;

public class SkillRepositoryImpl {
    public List<Skill> getAllSkills() {
        Connection conn = null;
        List<Skill> skills = new ArrayList<>();
        try {
            DataSource dataSource = DatabaseConnection.getSingleDataSourceInstance();
            conn = dataSource.getConnection();

            PreparedStatement statement = conn.prepareStatement("SELECT * FROM skills");
            ResultSet rs = statement.executeQuery();

            while (rs.next()) {
                Skill skill = new Skill();
                skill.setId(rs.getInt("id"));
                skill.setTitle(rs.getString("title"));
                skill.setLogo(rs.getString("logo"));
                skills.add(skill);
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
        return skills;
    }

    public void createSkill(Skill skill) {
        Connection conn = null;
        try {
            DataSource dataSource = DatabaseConnection.getSingleDataSourceInstance();
            conn = dataSource.getConnection();

            PreparedStatement statement = conn.prepareStatement("INSERT INTO skills (title, logo) VALUES (?, ?)");
            statement.setString(1, skill.getTitle());
            statement.setString(2, skill.getLogo());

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

    public void updateSkill(int id, Skill skill) {
        Connection conn = null;
        skill.setId(id);
        try {
            DataSource dataSource = DatabaseConnection.getSingleDataSourceInstance();
            conn = dataSource.getConnection();

            PreparedStatement statement = conn.prepareStatement(
                    "UPDATE skills SET title=?, logo=? WHERE id=?");
            statement.setString(1, skill.getTitle());
            statement.setString(2, skill.getLogo());
            statement.setInt(3, skill.getId());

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

    public void deleteSkill(int id) {
        Connection conn = null;
        try {
            DataSource dataSource = DatabaseConnection.getSingleDataSourceInstance();
            conn = dataSource.getConnection();

            PreparedStatement statement = conn.prepareStatement("DELETE FROM skills WHERE id=?");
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
