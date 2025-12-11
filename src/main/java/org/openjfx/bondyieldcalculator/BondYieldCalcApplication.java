package org.openjfx.bondyieldcalculator;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.openjfx.bondyieldcalculator.controllers.BondFormController;

import java.net.URL;

public class BondYieldCalcApplication extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(BondYieldCalcApplication.class.getResource("bond-view.fxml"));
        Scene scene = new Scene(loader.load(), 960, 600);

        stage.setScene(scene);

        stage.show();
    }
}
