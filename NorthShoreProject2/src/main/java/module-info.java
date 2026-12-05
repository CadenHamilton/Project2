module com.example.northshoreproject2 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.northshoreproject2 to javafx.fxml;
    exports com.example.northshoreproject2;
}