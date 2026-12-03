package org.mromichov.productviewer.presentation;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;

public class MainView {
    @FXML
    private VBox productListVBox;

    @FXML
    private Button addNewProductButton;

    @FXML
    private ScrollPane productsScroll;

    @FXML
    private VBox productCardVBox;


    @FXML
    protected void onAddButtonClick() {
        addNewProductButton.setText(addNewProductButton.getText().equals("Add product") ? "Добавить товар" : "Add product");
    }
}
