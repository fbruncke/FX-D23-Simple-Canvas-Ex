module com.example.fxd23simplecanvasex {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.fxd23simplecanvasex to javafx.fxml;
    exports com.example.fxd23simplecanvasex;
}