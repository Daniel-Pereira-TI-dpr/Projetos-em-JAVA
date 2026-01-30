module java.swing {
    requires javafx.controls;
    requires javafx.fxml;

    opens java.swing to javafx.fxml;
    exports java.swing;
}
