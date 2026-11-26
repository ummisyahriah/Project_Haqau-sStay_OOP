module com.mycompany.manajemenpenginapan {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.manajemenpenginapan to javafx.fxml;
    exports com.mycompany.manajemenpenginapan;
}
