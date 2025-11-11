package com.portfolio.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.sql.Array;

import javax.sql.DataSource;

import com.portfolio.DatabaseConnection;
import com.portfolio.entity.Project;

public class ProjectRepositoryImpl {
    public List<Project> getAllProject() {
        Connection conn = null;
        List<Project> projects = new ArrayList<>();
        try {
            DataSource dataSource = DatabaseConnection.getSingleDataSourceInstance();
            conn = dataSource.getConnection();

            PreparedStatement statement = conn.prepareStatement("SELECT * FROM projects");
            ResultSet rs = statement.executeQuery();

            while (rs.next()) {
                Project project = new Project();
                project.setId(rs.getInt("id"));
                project.setTitleFr(rs.getString("title_fr"));
                project.setTitleEn(rs.getString("title_en"));
                project.setImage(rs.getString("image"));
                project.setDescriptionFr(rs.getString("description_fr"));
                project.setDescriptionEn(rs.getString("description_en"));
                project.setGithub(rs.getString("github"));
                project.setWebsite(rs.getString("website"));

                Array tagsFr = rs.getArray("tags_fr");
                Array tagsEn = rs.getArray("tags_en");
                if (tagsFr != null)
                    project.setTagsFr(Arrays.asList((String[]) tagsFr.getArray()));
                if (tagsEn != null)
                    project.setTagsEn(Arrays.asList((String[]) tagsEn.getArray()));

                projects.add(project);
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
        return projects;
    }

    public void updateProject(int id, Project project) {
        Connection conn = null;
        project.setId(id);
        try {
            DataSource dataSource = DatabaseConnection.getSingleDataSourceInstance();
            conn = dataSource.getConnection();

            PreparedStatement statement = conn.prepareStatement(
                    "UPDATE projects SET title_fr=?, title_en=?, image=?, description_fr=?, description_en=?, tags_fr=?, tags_en=?, github=?, website=? WHERE id=?");
            Array tagsFrArray = conn.createArrayOf("text",
                    project.getTagsFr() != null ? project.getTagsFr().toArray() : new String[] {});
            Array tagsEnArray = conn.createArrayOf("text",
                    project.getTagsEn() != null ? project.getTagsEn().toArray() : new String[] {});

            statement.setString(1, project.getTitleFr());
            statement.setString(2, project.getTitleEn());
            statement.setString(3, project.getImage());
            statement.setString(4, project.getDescriptionFr());
            statement.setString(5, project.getDescriptionEn());
            statement.setArray(6, tagsFrArray);
            statement.setArray(7, tagsEnArray);
            statement.setString(8, project.getGithub());
            statement.setString(9, project.getWebsite());
            statement.setInt(10, project.getId());

            statement.executeUpdate();

            tagsFrArray.free();
            tagsEnArray.free();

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

    public void createProject(Project project) {
        Connection conn = null;
        try {
            DataSource dataSource = DatabaseConnection.getSingleDataSourceInstance();
            conn = dataSource.getConnection();

            PreparedStatement statement = conn.prepareStatement(
                    "INSERT INTO projects (title_fr, title_en, image, description_fr, description_en, tags_fr, tags_en, github, website) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)");
            Array tagsFrArray = conn.createArrayOf("text",
                    project.getTagsFr() != null ? project.getTagsFr().toArray() : new String[] {});
            Array tagsEnArray = conn.createArrayOf("text",
                    project.getTagsEn() != null ? project.getTagsEn().toArray() : new String[] {});

            statement.setString(1, project.getTitleFr());
            statement.setString(2, project.getTitleEn());
            statement.setString(3, project.getImage());
            statement.setString(4, project.getDescriptionFr());
            statement.setString(5, project.getDescriptionEn());
            statement.setArray(6, tagsFrArray);
            statement.setArray(7, tagsEnArray);
            statement.setString(8, project.getGithub());
            statement.setString(9, project.getWebsite());

            statement.executeUpdate();

            tagsFrArray.free();
            tagsEnArray.free();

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

    public void deleteProject(int id) {
        Connection conn = null;
        try {
            DataSource dataSource = DatabaseConnection.getSingleDataSourceInstance();
            conn = dataSource.getConnection();

            PreparedStatement statement = conn.prepareStatement("DELETE FROM projects WHERE id=?");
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