module com.example.fasttyping {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.fasttyping to javafx.fxml;
    opens com.example.fasttyping.controller to javafx.fxml;
    exports com.example.fasttyping;
}