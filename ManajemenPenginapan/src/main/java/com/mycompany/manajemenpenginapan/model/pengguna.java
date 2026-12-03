/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.manajemenpenginapan.model;

/**
 *
 * @author Ummi Syahriah
 */
public abstract class pengguna {

    // Encapsulation: atribut private, diakses lewat getter/setter
    private String idPengguna;
    private String nama;
    private String username;
    private String password;

    public pengguna(String idPengguna, String nama, String username, String password) {
        this.idPengguna = idPengguna;
        this.nama = nama;
        this.username = username;
        this.password = password;
    }

    // Cek apakah username & password yang diketik cocok dengan data pengguna ini
    public boolean login(String usernameInput, String passwordInput) {
        return username.equals(usernameInput) && password.equals(passwordInput);
    }

    public void logout() {
        System.out.println(nama + " telah logout.");
    }

    // Abstract: tidak ada isinya di sini, WAJIB ditulis ulang di Admin dan Petugas
    public abstract void tampilkanInfo();

    public String getIdPengguna() { return idPengguna; }
    public void setIdPengguna(String idPengguna) { this.idPengguna = idPengguna; }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}

