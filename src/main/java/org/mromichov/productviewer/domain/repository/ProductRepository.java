package org.mromichov.productviewer.domain.repository;

import org.mromichov.product.Product;

import java.util.List;

public interface ProductRepository {
    List<Product> getProducts();
}
