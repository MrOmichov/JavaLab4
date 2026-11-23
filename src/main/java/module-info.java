module org.mromichov.java {
    requires javafx.controls;
    requires javafx.fxml;
    requires JavaLab3;
    requires java.sql;


    opens org.mromichov.java to javafx.fxml;
    exports org.mromichov.java;
}