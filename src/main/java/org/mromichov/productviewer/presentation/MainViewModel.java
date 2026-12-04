package org.mromichov.productviewer.presentation;

import javafx.beans.property.*;
import javafx.collections.ObservableList;
import org.mromichov.product.PieceProduct;
import org.mromichov.product.Product;

public class MainViewModel {
    private Product selectedProduct = new PieceProduct("Apple", "awesome", 1);
    private ObservableList<Product> productList = new SimpleListProperty<>();
    private boolean alreadySelected = false;

    public MainViewModel() {

    }

    public Product getSelectedProduct() {
        if (alreadySelected) {
            alreadySelected = false;
            return selectedProduct;
        } else {
            alreadySelected = true;
            return null;
        }
    }
}
