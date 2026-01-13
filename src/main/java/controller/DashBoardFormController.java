package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

public class DashBoardFormController {

    @FXML
    private Label lblName;


    public void initialize() {

        if (LoginFormController.loggedInUserName != null) {
            lblName.setText("Welcome, " + LoginFormController.loggedInUserName + "!");
        }
    }

    @FXML
    void btnlogoutOnAction(ActionEvent event) throws IOException {

        Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        currentStage.close();


        Stage loginStage = new Stage();
        loginStage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/Login_Fom.fxml"))));
        loginStage.setTitle("Login");
        loginStage.show();
    }
}