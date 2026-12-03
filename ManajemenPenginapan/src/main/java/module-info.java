module com.mycompany.manajemenpenginapan {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.mycompany.manajemenpenginapan to javafx.fxml;
    opens com.mycompany.manajemenpenginapan.controller to javafx.fxml;

    exports com.mycompany.manajemenpenginapan;
}