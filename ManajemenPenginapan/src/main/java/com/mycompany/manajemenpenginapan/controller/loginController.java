
package com.mycompany.manajemenpenginapan.controller;

import com.mycompany.manajemenpenginapan.App;
import com.mycompany.manajemenpenginapan.dao.penggunaDAO;
import com.mycompany.manajemenpenginapan.model.pengguna;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class loginController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    private final penggunaDAO penggunaDAO = new penggunaDAO();

    @FXML
    private void handleLogin() throws IOException {

        String username = usernameField.getText().trim();
        String password = passwordField.getText();

        if (username.isEmpty() || password.isEmpty()) {
            tampilkanPesan("Peringatan",
                    "Username dan password harus diisi!",
                    Alert.AlertType.WARNING);
            return;
        }

        pengguna user = penggunaDAO.login(username, password);

        if (user != null) {
            App.setRoot("dashboardView");
        } else {
            tampilkanPesan("Login Gagal",
                    "Username atau password salah!",
                    Alert.AlertType.ERROR);
        }
    }

    private void tampilkanPesan(String judul, String pesan,
                                Alert.AlertType tipe) {
        Alert alert = new Alert(tipe);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }
}
