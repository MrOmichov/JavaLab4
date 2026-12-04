package org.mromichov.productviewer.presentation;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import org.mromichov.productviewer.presentation.component.ProductCardVBox;

public class MainView {
    MainViewModel viewModel = new MainViewModel();

    @FXML
    private HBox rootContainer;

    @FXML
    private VBox productListVBox;

    @FXML
    private Button addNewProductButton;

    @FXML
    private ScrollPane productsScroll;

    @FXML
    private ProductCardVBox productCardVBox = new ProductCardVBox();

    @FXML
    private void initialize() {
        HBox.setHgrow(productCardVBox, Priority.ALWAYS);
        productCardVBox.setPrefHeight(200.0);
        productCardVBox.setPrefWidth(200.0);
        productCardVBox.setProduct(viewModel.getSelectedProduct());
        rootContainer.getChildren().add(productCardVBox);
    }

    @FXML
    protected void onAddButtonClick() {
        productCardVBox.setProduct(viewModel.getSelectedProduct());
    }
}
