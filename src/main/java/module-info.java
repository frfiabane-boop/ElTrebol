module cl.duoc.eltrebol {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens cl.duoc.eltrebol to javafx.fxml;
    opens cl.duoc.eltrebol.controller to javafx.fxml;
    exports cl.duoc.eltrebol;
}