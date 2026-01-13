package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.mindrot.jbcrypt.BCrypt;
import repository.UserRepository;
import model.Users;

public class LoginFormController {

    @FXML
    private TextField txtEmail;

    @FXML
    private PasswordField txtPassword;

    public static String loggedInUserName;

    private UserRepository userRepository = new UserRepository();

    @FXML
    void btnSignInOnAction(ActionEvent event) {
        String email = txtEmail.getText().trim();
        String password = txtPassword.getText();

        try {

            Users user = userRepository.getUserByEmail(email);

            if (user != null) {
                String dbHashedPassword = user.getPassword();

                if (BCrypt.checkpw(password, dbHashedPassword)) {

                    loggedInUserName = user.getFirstName();

                    new Alert(Alert.AlertType.INFORMATION, "Login Successful!").show();

                    Stage stage = (Stage) txtEmail.getScene().getWindow();
                    stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/Dashabaoard_Form.fxml"))));
                    stage.setTitle("Dashboard");
                    stage.centerOnScreen();
                    stage.show();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Password incorrect!").show();
                }
            } else {
                new Alert(Alert.AlertType.WARNING, "user not found!").show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error: " + e.getMessage()).show();
        }
    }

    @FXML
    void btnSignUpOnAction(ActionEvent event) {
        try {
            Stage stage = (Stage) txtEmail.getScene().getWindow();
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/Sign_Up_Form.fxml"))));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}