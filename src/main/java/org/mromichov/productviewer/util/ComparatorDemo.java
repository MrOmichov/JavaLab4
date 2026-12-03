package org.mromichov.productviewer.util;

import org.mromichov.product.Product;

import java.util.Arrays;
import java.util.Comparator;

public class ComparatorDemo {
    public static <T extends Product> void sortGoods(T[] products, Comparator<? super Product> comparator) {
        Arrays.sort(products, comparator);
    }
}
