module model.motorsur {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires com.oracle.database.jdbc;

    exports pro.motorsur;
    exports pro.motorsur.modelo;


    opens pro.motorsur to javafx.fxml;
    opens pro.motorsur.controller to javafx.fxml;
}