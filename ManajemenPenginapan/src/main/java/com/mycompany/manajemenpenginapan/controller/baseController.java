
package com.mycompany.manajemenpenginapan.controller;

import com.mycompany.manajemenpenginapan.App;
import java.io.IOException;
import javafx.fxml.FXML;

public class baseController {

    @FXML
    public void bukaDashboard() throws IOException {
        App.setRoot("dashboardView");
    }

    @FXML
    public void bukaPengguna() throws IOException {
        App.setRoot("penggunaView");
    }

    @FXML
    public void bukaKamar() throws IOException {
        App.setRoot("kamarView");
    }

    @FXML
    public void bukaTamu() throws IOException {
        App.setRoot("tamuView");
    }

    @FXML
    public void bukaReservasi() throws IOException {
        App.setRoot("reservasiView");
    }

    @FXML
    public void bukaPembayaran() throws IOException {
        App.setRoot("pembayaranView");
    }

    @FXML
    public void bukaLogin() throws IOException {
        App.setRoot("loginView");
    }
}
