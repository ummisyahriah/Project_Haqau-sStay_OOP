package com.mycompany.manajemenpenginapan.config;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class databaseConnection {

    private static final String DB_PATH = "database/HaqausStay2.db.db";
    private static final String URL = "jdbc:sqlite:" + DB_PATH;

    public static Connection getConnection() {
        try {
            // Cek sementara: hapus 3 baris ini kalau koneksi sudah beres
            File f = new File(DB_PATH);
            System.out.println("Path: " + f.getAbsolutePath());
            System.out.println("Ada? " + f.exists());

            Connection connection = DriverManager.getConnection(URL);

            try (Statement stmt = connection.createStatement()) {
                stmt.execute("PRAGMA foreign_keys = ON");
            }

            System.out.println("Database berhasil terhubung!");
            return connection;

        } catch (SQLException e) {
            System.out.println("Database gagal terhubung!");
            e.printStackTrace();
            return null;
        }
    }
}