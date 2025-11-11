package com.portfolio.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import com.portfolio.DatabaseConnection;
import com.portfolio.entity.ServiceItem;

public class ServiceItemRepositoryImpl {
    public List<ServiceItem> getAllServiceItem() {
        Connection conn = null;
        List<ServiceItem> serviceItems = new ArrayList<>();
        try {
            DataSource dataSource = DatabaseConnection.getSingleDataSourceInstance();
            conn = dataSource.getConnection();

            PreparedStatement statement = conn.prepareStatement("SELECT * FROM services");
            ResultSet rs = statement.executeQuery();

            while (rs.next()) {
                ServiceItem serviceItem = new ServiceItem();
                serviceItem.setId(rs.getInt("id"));
                serviceItem.setPicture(rs.getString("picture"));
                serviceItem.setAltFr(rs.getString("alt_fr"));
                serviceItem.setAltEn(rs.getString("alt_en"));
                serviceItem.setTitleFr(rs.getString("title_fr"));
                serviceItem.setTitleEn(rs.getString("title_en"));
                serviceItem.setDescriptionFr(rs.getString("description_fr"));
                serviceItem.setDescriptionEn(rs.getString("description_en"));
                serviceItems.add(serviceItem);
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
        return serviceItems;
    }

    public void updateServiceItem(int id, ServiceItem serviceItem) {
        Connection conn = null;
        serviceItem.setId(id);
        try {
            DataSource dataSource = DatabaseConnection.getSingleDataSourceInstance();
            conn = dataSource.getConnection();

            PreparedStatement statement = conn.prepareStatement(
                    "UPDATE services SET picture=?, alt_fr=?, alt_en=?, title_fr=?, title_en=?, description_fr=?, description_en=? WHERE id=?");
            statement.setString(1, serviceItem.getPicture());
            statement.setString(2, serviceItem.getAltFr());
            statement.setString(3, serviceItem.getAltEn());
            statement.setString(4, serviceItem.getTitleFr());
            statement.setString(5, serviceItem.getTitleEn());
            statement.setString(6, serviceItem.getDescriptionFr());
            statement.setString(7, serviceItem.getDescriptionEn());
            statement.setInt(8, serviceItem.getId());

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

    public void createServiceItem(ServiceItem serviceItem) {
        Connection conn = null;
        try {
            DataSource dataSource = DatabaseConnection.getSingleDataSourceInstance();
            conn = dataSource.getConnection();

            PreparedStatement statement = conn.prepareStatement(
                    "INSERT INTO services (picture, alt_fr, alt_en, title_fr, title_en, description_fr, description_en) VALUES (?, ?, ?, ?, ?, ?, ?)");
            statement.setString(1, serviceItem.getPicture());
            statement.setString(2, serviceItem.getAltFr());
            statement.setString(3, serviceItem.getAltEn());
            statement.setString(4, serviceItem.getTitleFr());
            statement.setString(5, serviceItem.getTitleEn());
            statement.setString(6, serviceItem.getDescriptionFr());
            statement.setString(7, serviceItem.getDescriptionEn());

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

    public void deleteServiceItem(int id) {
        Connection conn = null;
        try {
            DataSource dataSource = DatabaseConnection.getSingleDataSourceInstance();
            conn = dataSource.getConnection();

            PreparedStatement statement = conn.prepareStatement("DELETE FROM services WHERE id=?");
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
