package org.mromichov.productviewer.presentation.component;

import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import org.mromichov.product.Product;

public class ProductCardVBox extends VBox {
    public void setProduct(Product product) {
        getChildren().clear();
        if (product == null) {
            getChildren().add(new Label("Товар не выбран"));
        } else {
            Label name = new Label("Имя " + product.getName());
            Label description = new Label("Описание " + product.getDescription());
            getChildren().addAll(name, description);
        }
    }
}
