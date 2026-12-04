module org.mromichov.productviewer {
    requires javafx.controls;
    requires javafx.fxml;
    requires JavaLab3;
    requires java.sql;
    requires org.xerial.sqlitejdbc;


    opens org.mromichov.productviewer to javafx.fxml;
    exports org.mromichov.productviewer;
    exports org.mromichov.productviewer.presentation;
    opens org.mromichov.productviewer.presentation to javafx.fxml;
}