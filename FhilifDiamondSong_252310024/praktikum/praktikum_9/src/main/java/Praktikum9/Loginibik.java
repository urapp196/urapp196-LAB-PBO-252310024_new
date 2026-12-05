package Praktikum9;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class Loginibik {

    @FXML
    private TextField Email;

    @FXML
    private PasswordField Password;

    @FXML
    void HandleLogin(ActionEvent event) {
        String emailInput = Email.getText().trim();
        String passwordInput = Password.getText();

        Alert alert;
        if (emailInput.isEmpty() || passwordInput.isEmpty()) {
            alert = new Alert(AlertType.WARNING);
            alert.setHeaderText("Data belum lengkap");
            alert.setContentText("Email dan password harus diisi.");
        } else {
            alert = new Alert(AlertType.INFORMATION);
            alert.setHeaderText("Login berhasil");
            alert.setContentText("Email: " + emailInput);
        }

        alert.setTitle("Status Login");
        alert.showAndWait();
    }
}