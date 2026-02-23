module com.mycompany.naturales {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.naturales to javafx.fxml;
    exports com.mycompany.naturales;
}
