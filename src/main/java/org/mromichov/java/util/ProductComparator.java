package org.mromichov.java.util;

import org.mromichov.product.Product;

import java.util.Comparator;

public class ProductComparator<T extends Product> implements Comparator<T> {
    @Override
    public int compare(T product1, T product2) {
        if (product1.getName().equals(product2.getName()))
            return product1.getDescription().compareTo(product2.getDescription());
        return product1.getName().compareTo(product2.getName());
    }
}
