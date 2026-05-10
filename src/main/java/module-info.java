module com.example.whatsupbro {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.whatsupbro to javafx.fxml;
    exports com.example.whatsupbro;
}