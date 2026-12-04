package org.mromichov.productviewer.util;

import org.junit.jupiter.api.Test;
import org.mromichov.product.PieceProduct;
import org.mromichov.product.Product;
import org.mromichov.product.WeightedProduct;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ProductComparatorTest {
    ProductComparator comparator = new ProductComparator();
    @Test
    public void comparesByNameCorrectly() {
        Product product1 = new PieceProduct("Apple", "zdorovo", 100);
        Product product2 = new WeightedProduct("Beans", "awesome");
        assertTrue(comparator.compare(product1, product2) < 0);
    }

    @Test
    public void comparesByDescriptionCorrectly() {
        Product product1 = new PieceProduct("Apple", "awesome", 100);
        Product product2 = new WeightedProduct("Apple", "bad");
        assertTrue(comparator.compare(product1, product2) < 0);
    }

    @Test
    public void givesZeroWhenProductsAreEqual() {
        Product product1 = new PieceProduct("Apple", "awesome", 100);
        Product product2 = new WeightedProduct("Apple", "awesome");
        assertEquals(0, comparator.compare(product1, product2));
    }
}
