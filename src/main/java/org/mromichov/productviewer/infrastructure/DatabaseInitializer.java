package org.mromichov.productviewer.infrastructure;

import org.mromichov.productviewer.infrastructure.exception.DatabaseInitializationException;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseInitializer {
    public void initialize() {
        try(Connection connection = DriverManager.getConnection("javafx:sqlite:%localappdata%/products.db")) {
            Statement statement = connection.createStatement();

            statement.execute(
                """
                    CREATE TABLE products (
                        id INT PRIMARY KEY AUTOINCREMENT,
                        name TEXT NOT NULL CHECK (LENGTH(TRIM(name)) > 0),
                        description TEXT UNIQUE NOT NULL CHECK (LENGTH(TRIM(name)) > 0)
                    );
                """
            );
        } catch (SQLException e) {
            throw new DatabaseInitializationException("Failed to create database");
        }
    }
}
