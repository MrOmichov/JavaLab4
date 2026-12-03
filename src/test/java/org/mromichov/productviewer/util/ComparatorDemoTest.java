package org.mromichov.productviewer.util;

import org.junit.jupiter.api.Test;
import org.mromichov.product.PieceProduct;
import org.mromichov.product.Product;
import org.mromichov.product.ProductPackage;
import org.mromichov.product.WeightedProduct;
import org.mromichov.product.packaged.PackagedPieceProduct;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ComparatorDemoTest {
    @Test
    public void sortsProductsCorrectlyWithGivenProductComparator() {
        Product product3 = new PackagedPieceProduct("A", "a", 1, 3, new ProductPackage("My package", 1));
        Product product2 = new PieceProduct("A", "z", 2);
        Product product1 = new WeightedProduct("B", "a");
        Product[] products = {product1, product2, product3};

        ComparatorDemo.sortGoods(products, new ProductComparator());
        assertEquals(product3, products[0]);
        assertEquals(product2, products[1]);
        assertEquals(product1, products[2]);
    }
}
