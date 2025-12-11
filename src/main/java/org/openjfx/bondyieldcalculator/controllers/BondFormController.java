package org.openjfx.bondyieldcalculator.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import org.openjfx.bondyieldcalculator.exceptions.BondException;
import org.openjfx.bondyieldcalculator.model.BondYield;

import java.util.Objects;

public class BondFormController {
    @FXML
    public TextField faceValueInput;
    public TextField yearsToMaturityInput;
    public TextField annualCouponInput;
    public Button submitButton;
    public TextField currentYieldInfo;
    public TextArea bondInfo;
    public TextField currentYieldToMaturity;


    @FXML
    protected void onSubmitButtonClick() {
        boolean badInput = false;
        if (faceValueInput.getText().isBlank()) {
            faceValueInput.setText("Please enter value!");
            faceValueInput.setStyle("-fx-border-color: #ff0000");
            badInput = true;
        }
        if (yearsToMaturityInput.getText().isBlank()) {
            yearsToMaturityInput.setText("Please enter value!");
            yearsToMaturityInput.setStyle("-fx-border-color: #ff0000");
            badInput = true;
        }
        if (annualCouponInput.getText().isBlank() || Objects.equals(annualCouponInput.getText(), "Enter dollar amount")) {
            annualCouponInput.setText("Please enter value!");
            annualCouponInput.setStyle("-fx-border-color: #ff0000");
            badInput = true;
        }
        if (badInput) {
            return;
        }

        double face = Double.parseDouble(faceValueInput.getText());
        double ytm = Double.parseDouble(yearsToMaturityInput.getText());
        double coupon = Double.parseDouble(annualCouponInput.getText());

        try {
            BondYield bond = new BondYield(face, coupon, ytm);
            bondInfo.setText("Current bond: " + bond.toString());
            currentYieldInfo.setText("Current Yield: " + bond.getCurrentYield());
            currentYieldToMaturity.setText("Current YieldTM: " + bond.getYieldToMaturity());
        } catch (BondException e) {
            bondInfo.setText(e.toString());
        }

        faceValueInput.setStyle("-fx-border-color: none");
        yearsToMaturityInput.setStyle("-fx-border-color: none");
        annualCouponInput.setStyle("-fx-border-color: none");
    }
}
