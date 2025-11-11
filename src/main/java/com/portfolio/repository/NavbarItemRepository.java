package com.portfolio.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import com.portfolio.DatabaseConnection;
import com.portfolio.entity.NavbarItem;

public class NavbarItemRepository {
    public List<NavbarItem> getAllNavbarItem() {
        Connection conn = null;
        List<NavbarItem> navbarItems = new ArrayList<>();
        try {
            DataSource dataSource = DatabaseConnection.getSingleDataSourceInstance();
            conn = dataSource.getConnection();

            PreparedStatement statement = conn.prepareStatement("SELECT * FROM navbar");
            ResultSet rs = statement.executeQuery();

            while (rs.next()) {
                NavbarItem navbarItem = new NavbarItem();
                navbarItem.setId(rs.getInt("id"));
                navbarItem.setPage(rs.getString("page"));
                navbarItem.setLink(rs.getString("link"));
                navbarItem.setTitleFr(rs.getString("title_fr"));
                navbarItem.setTitleEn(rs.getString("title_en"));
                navbarItems.add(navbarItem);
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
        return navbarItems;
    }

    public void createNavbarItem(NavbarItem navbarItem) {
        Connection conn = null;
        try {
            DataSource dataSource = DatabaseConnection.getSingleDataSourceInstance();
            conn = dataSource.getConnection();

            PreparedStatement statement = conn
                    .prepareStatement("INSERT INTO navbar (page, link, title_fr, title_en) VALUES (?, ?, ?, ?)");
            statement.setString(1, navbarItem.getPage());
            statement.setString(2, navbarItem.getLink());
            statement.setString(3, navbarItem.getTitleFr());
            statement.setString(4, navbarItem.getTitleEn());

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

    public void updateNavbarItem(int id, NavbarItem navbarItem) {
        Connection conn = null;
        navbarItem.setId(id);
        try {
            DataSource dataSource = DatabaseConnection.getSingleDataSourceInstance();
            conn = dataSource.getConnection();

            PreparedStatement statement = conn.prepareStatement(
                    "UPDATE navbar SET page=?, link=?, title_fr=?, title_en=? WHERE id=?");
            statement.setString(1, navbarItem.getPage());
            statement.setString(2, navbarItem.getLink());
            statement.setString(3, navbarItem.getTitleFr());
            statement.setString(4, navbarItem.getTitleEn());
            statement.setInt(5, navbarItem.getId());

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

    public void deleteNavbarItem(int id) {
        Connection conn = null;
        try {
            DataSource dataSource = DatabaseConnection.getSingleDataSourceInstance();
            conn = dataSource.getConnection();

            PreparedStatement statement = conn.prepareStatement("DELETE FROM navbar WHERE id=?");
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
