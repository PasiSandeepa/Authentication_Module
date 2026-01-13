package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.mindrot.jbcrypt.BCrypt;
import repository.UserRepository;
import model.Users;

import java.io.IOException;
import java.sql.SQLException;

public class SignUpFormController {

    @FXML private TextField txtemailaddress;
    @FXML private TextField txtfirstname;
    @FXML private TextField txtlastname;
    @FXML private TextField txtpassword;
    @FXML private TextField txtreenterpassword;

    private UserRepository userRepository = new UserRepository();

    @FXML
    void btnRegisterOnAction(ActionEvent event) {
        String firstName = txtfirstname.getText().trim();
        String lastName = txtlastname.getText().trim();
        String email = txtemailaddress.getText().trim();
        String password = txtpassword.getText();
        String reEnterPassword = txtreenterpassword.getText();


        if (firstName.isEmpty() || lastName.isEmpty() || email.isEmpty() || password.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "All fields are required!");
            return;
        }


        if (!email.toLowerCase().endsWith("@gmail.com")) {
            showAlert(Alert.AlertType.ERROR, "Invalid Email", "Email must end with @gmail.com!");
            return;
        }


        String passwordPattern = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=])(?=\\S+$).{8,}$";
        if (!password.matches(passwordPattern)) {
            showAlert(Alert.AlertType.ERROR, "Weak Password",
                    "Password must be at least 8 characters long.");
            return;
        }


        if (!password.equals(reEnterPassword)) {
            showAlert(Alert.AlertType.ERROR, "Mismatch", "Passwords do not match!");
            return;
        }

        try {

            String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());


            Users user = new Users(firstName, lastName, email, hashedPassword);
            boolean isSaved = userRepository.saveUser(user);

            if (isSaved) {
                showAlert(Alert.AlertType.INFORMATION, "Success", "Registration Successful!");
                navigateToLogin();
            }

        } catch (SQLException | ClassNotFoundException | IOException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Database Error", "Email already exists or System error!");
        }
    }


    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    private void navigateToLogin() throws IOException {
        Stage stage = (Stage) txtemailaddress.getScene().getWindow();
        stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/Login_Fom.fxml"))));
        stage.setTitle("Login");
        stage.show();
    }

    @FXML
    void btnBacktologinOnAction(ActionEvent event) throws IOException {
        navigateToLogin();
    }
}