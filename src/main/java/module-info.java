module org.example.ejerciciospgv {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.ejerciciospgv to javafx.fxml;
    exports org.example.ejerciciospgv;
}