module cl.duoc.eltrebol {
    requires javafx.controls;
    requires javafx.fxml;


    opens cl.duoc.eltrebol to javafx.fxml;
    exports cl.duoc.eltrebol;
}