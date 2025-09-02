module com.example.av1_hashestatico {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.example.av1_hashestatico to javafx.fxml;
    exports com.example.av1_hashestatico;
}