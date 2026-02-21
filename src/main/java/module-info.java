module com.sau.cr {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires java.sql;


    opens com.sau.cr to javafx.fxml;
    exports com.sau.cr;
    exports com.sau.cr.controller;
    opens com.sau.cr.controller to javafx.fxml;
    exports com.sau.cr.db;
    opens com.sau.cr.db to javafx.fxml;
}