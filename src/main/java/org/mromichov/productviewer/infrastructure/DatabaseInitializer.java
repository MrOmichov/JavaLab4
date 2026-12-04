package org.mromichov.productviewer.infrastructure;

import org.mromichov.productviewer.infrastructure.exception.DatabaseInitializationException;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DatabaseInitializer {
    public static void initialize() {
        try {
            String userHome = System.getProperty("user.home");
            Path appDir = Paths.get(userHome, "AppData", "Local", "MyApp");
            Path dbPath = appDir.resolve("products.db").toAbsolutePath();
            Files.createDirectories(appDir);

            Connection connection = DriverManager.getConnection("jdbc:sqlite:" + dbPath);
            Statement statement = connection.createStatement();


            statement.execute(
                    """
                                CREATE TABLE IF NOT EXISTS products(
                                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                                    name TEXT NOT NULL CHECK (LENGTH(TRIM(name)) > 0),
                                    description TEXT UNIQUE NOT NULL CHECK (LENGTH(TRIM(name)) > 0)
                                );
                            """
            );
        } catch (Exception e) {
            throw new DatabaseInitializationException("Failed to create database", e);
        }
    }
}
