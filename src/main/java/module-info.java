module org.openjfx.bondyieldcalculator {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.openjfx.bondyieldcalculator to javafx.fxml;

    exports org.openjfx.bondyieldcalculator;
    exports org.openjfx.bondyieldcalculator.controllers;
    opens org.openjfx.bondyieldcalculator.controllers to javafx.fxml;
}