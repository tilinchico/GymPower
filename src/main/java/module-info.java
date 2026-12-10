module cl.duoc.gympower {
    requires javafx.controls;
    requires javafx.fxml;


    opens cl.duoc.gympower to javafx.fxml;
    exports cl.duoc.gympower;
}