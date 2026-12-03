package org.mromichov.productviewer.data.repository;

import org.mromichov.productviewer.domain.repository.ProductRepository;
import org.mromichov.product.Product;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

public class ProductRepositoryImpl implements ProductRepository {

    @Override
    public List<Product> getProducts() {
        try (Connection connection = DriverManager.getConnection("jdbc:sqlite:%localappdata%/products.db")) {
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);
            statement.execute("SELECT name, product FROM");
        } catch (SQLException e) {

        }
        return List.of();
    }
}
