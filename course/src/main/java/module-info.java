module com.example.course {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.ikonli.javafx;

    opens com.example.course to javafx.fxml;
    exports com.example.course;
}