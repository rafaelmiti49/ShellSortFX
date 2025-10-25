module com.example.shellsortfx {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.shellsortfx to javafx.fxml;
    exports com.example.shellsortfx;
}