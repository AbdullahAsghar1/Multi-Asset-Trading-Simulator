module com.example.multiassettradingsimulator {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.example.multiassettradingsimulator to javafx.fxml;
    exports com.example.multiassettradingsimulator;
    opens com.example.multiassettradingsimulator.models to javafx.base;
}