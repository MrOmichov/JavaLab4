package org.mromichov.productviewer.util;

import org.mromichov.product.Product;

import java.util.Comparator;

public class ProductComparator implements Comparator<Product> {
    @Override
    public int compare(Product product1, Product product2) {
        if (product1.getName().equals(product2.getName()))
            return product1.getDescription().compareTo(product2.getDescription());
        return product1.getName().compareTo(product2.getName());
    }
}
