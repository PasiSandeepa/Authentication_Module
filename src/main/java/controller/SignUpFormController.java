package controller;

import db.DBConnection; // DBConnection class එක තියෙන package එක
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.mindrot.jbcrypt.BCrypt;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class SignUpFormController {

    @FXML
    private TextField txtemailaddress;

    @FXML
    private TextField txtfirstname;

    @FXML
    private TextField txtlastname;

    @FXML
    private TextField txtpassword;

    @FXML
    private TextField txtreenterpassword;

    @FXML
    void btnBacktologinOnAction(ActionEvent event) throws IOException {
        Stage stage = (Stage) txtemailaddress.getScene().getWindow();
        stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/Login_Fom.fxml"))));
        stage.show();
    }

    @FXML
    void btnRegisterOnAction(ActionEvent event) {
        String firstName = txtfirstname.getText();
        String lastName = txtlastname.getText();
        String email = txtemailaddress.getText();
        String password = txtpassword.getText();
        String reEnterPassword = txtreenterpassword.getText();


        if (!email.endsWith("@gmail.com")) {
            new Alert(Alert.AlertType.ERROR, "\n" +
                    "40\n" +
                    "The email must end with @gmail.com.!").show();
            return;
        }


        if (!password.equals(reEnterPassword)) {
            new Alert(Alert.AlertType.ERROR, "Passwords don't match!").show();
            return;
        }


        String passwordRegex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*[@$!%*?&]).{8,}$";
        if (!password.matches(passwordRegex)) {
            new Alert(Alert.AlertType.ERROR, "At least 8 characters!").show();
            return;
        }

        try {

            String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());

            Connection connection = DBConnection.getInstance().getConnection();


            String sql = "INSERT INTO users (first_name, last_name, email, password) VALUES (?, ?, ?, ?)";
            PreparedStatement pstm = connection.prepareStatement(sql);
            pstm.setString(1, firstName);
            pstm.setString(2, lastName);
            pstm.setString(3, email);
            pstm.setString(4, hashedPassword);

            int result = pstm.executeUpdate();

            if (result > 0) {
                new Alert(Alert.AlertType.INFORMATION, "Loging SuccesFully!").show();


                Stage stage = (Stage) txtemailaddress.getScene().getWindow();
                stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/Login_Fom.fxml"))));
            }

        } catch (SQLException | ClassNotFoundException | IOException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Email AlReady Exits!").show();
        }
    }
}