module wedding.planner {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens ui to javafx.fxml;
    opens ui.controller to javafx.fxml;
    opens entite to javafx.base;

    exports ui;
    exports ui.controller;
}
