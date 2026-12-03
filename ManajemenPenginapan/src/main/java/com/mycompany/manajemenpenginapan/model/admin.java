/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.manajemenpenginapan.model;

/**
 *
 * @author Ummi Syahriah
 */
public class admin extends pengguna {

    public admin(String idPengguna, String nama, String username, String password) {
        super(idPengguna, nama, username, password);
    }

    public void kelolaPengguna() {
        System.out.println("Admin membuka menu kelola pengguna.");
    }

    public void kelolaTamu() {
        System.out.println("Admin membuka menu kelola tamu.");
    }

    public void kelolaKamar() {
        System.out.println("Admin membuka menu kelola kamar.");
    }

    public void kelolaReservasi() {
        System.out.println("Admin membuka menu kelola reservasi.");
    }

    public void kelolaPembayaran() {
        System.out.println("Admin membuka menu kelola pembayaran.");
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("Admin | ID: " + getIdPengguna()
                + " | Nama: " + getNama()
                + " | Username: " + getUsername());
    }
}

    
