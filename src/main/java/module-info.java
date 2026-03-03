module org.example.asteroids {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.asteroids to javafx.fxml;
    exports org.example.asteroids;
}