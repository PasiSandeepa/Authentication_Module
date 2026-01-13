package controller;

import db.DBConnection;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.mindrot.jbcrypt.BCrypt;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginFormController {

    @FXML
    private TextField txtEmail;

    @FXML
    private PasswordField txtPassword;


    public static String loggedInUserName;

    @FXML
    void btnSignInOnAction(ActionEvent event) {
        String email = txtEmail.getText().trim();
        String password = txtPassword.getText();

        if (!email.endsWith("@gmail.com")) {
            new Alert(Alert.AlertType.ERROR, "Invalid Email! Must end with @gmail.com").show();
            return;
        }

        try {
            Connection connection = DBConnection.getInstance().getConnection();

            String sql = "SELECT * FROM users WHERE email = ?";
            PreparedStatement pstm = connection.prepareStatement(sql);
            pstm.setString(1, email);
            ResultSet resultSet = pstm.executeQuery();

            if (resultSet.next()) {
                String dbHashedPassword = resultSet.getString("password");

                if (BCrypt.checkpw(password, dbHashedPassword)) {


                    loggedInUserName = resultSet.getString("first_name");

                    new Alert(Alert.AlertType.INFORMATION, "Login Successful!").show();


                    Stage stage = (Stage) txtEmail.getScene().getWindow();
                    stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/Dashabaoard_Form.fxml"))));
                    stage.setTitle("Dashboard");
                    stage.centerOnScreen();
                    stage.show();

                } else {
                    new Alert(Alert.AlertType.ERROR, "Incorrect Password!").show();
                }
            } else {
                new Alert(Alert.AlertType.WARNING, "No user found with this email!").show();
            }

        } catch (SQLException | ClassNotFoundException | IOException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "System Error: " + e.getMessage()).show();
        }
    }

    @FXML
    void btnSignUpOnAction(ActionEvent event) throws IOException {
        Stage stage = (Stage) txtEmail.getScene().getWindow();
        stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/Sign_Up_Form.fxml"))));
        stage.show();
    }
}