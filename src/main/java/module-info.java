module cl.duoc.gympower {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens cl.duoc.gympower to javafx.fxml;
    opens cl.duoc.gympower.controller to javafx.fxml;
    opens cl.duoc.gympower.model to javafx.base;
    exports cl.duoc.gympower;
}