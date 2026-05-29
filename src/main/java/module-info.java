module com.example.studentmanaementsystem {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires org.postgresql.jdbc;

    opens com.example to javafx.fxml;
    exports com.example;
}