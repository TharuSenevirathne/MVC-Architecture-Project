module com.example.lihini_electrical {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires lombok;
    requires net.sf.jasperreports.core;
    requires java.mail;


    opens com.example.lihini_electrical.DTO.TM to javafx.base;
    opens com.example.lihini_electrical.Controller to javafx.fxml;
    exports com.example.lihini_electrical;
}
