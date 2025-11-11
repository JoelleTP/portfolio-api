package com.portfolio;

import javax.sql.DataSource;

import org.apache.commons.dbcp2.BasicDataSource;

public class DatabaseConnection {
    private static BasicDataSource singleDataSource;

    public static synchronized DataSource getSingleDataSourceInstance() {
        if (singleDataSource == null) {
            try {
                Class.forName("org.postgresql.Driver");
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("PostgreSQL JDBC driver not found on classpath", e);
            }
            singleDataSource = new BasicDataSource();
            singleDataSource.setInitialSize(5);
            singleDataSource.setUrl("jdbc:postgresql://localhost:5432/Portfolio_db");
            singleDataSource.setUsername("postgres");
            singleDataSource.setPassword("philae68740");
        }
        return singleDataSource;
    }

}
