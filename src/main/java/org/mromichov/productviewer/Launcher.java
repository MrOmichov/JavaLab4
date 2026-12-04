package org.mromichov.productviewer;

import javafx.application.Application;
import org.mromichov.productviewer.infrastructure.DatabaseInitializer;

public class Launcher {
    public static void main(String[] args) {
        DatabaseInitializer.initialize();
        Application.launch(ProductViewerApplication.class, args);
    }
}
