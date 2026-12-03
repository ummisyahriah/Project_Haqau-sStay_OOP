/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.manajemenpenginapan.model;

/**
 *
 * @author Ummi Syahriah
 */
public class petugas extends pengguna{
    private String jabatan;

    public petugas(String idPengguna, String nama, String username, String password, String jabatan) {
        super(idPengguna, nama, username, password);
        this.jabatan = jabatan;
    }

    // Hanya lihat & cari pengguna (tanpa tambah/edit/hapus)
    public void lihatPengguna() {
        System.out.println("Petugas melihat daftar pengguna.");
    }

    public void cariPengguna() {
        System.out.println("Petugas mencari data pengguna.");
    }

    public void kelolaTamu() {
        System.out.println("Petugas membuka menu kelola tamu.");
    }

    public void kelolaKamar() {
        System.out.println("Petugas membuka menu kelola kamar.");
    }

    public void kelolaReservasi() {
        System.out.println("Petugas membuka menu kelola reservasi.");
    }

    public void kelolaPembayaran() {
        System.out.println("Petugas membuka menu kelola pembayaran.");
    }

    // Petugas memeriksa pembayaran tertentu, hasilnya dari method milik Pembayaran
    public boolean verifikasiPembayaran(pembayaran pembayaran) {
        return pembayaran.verifikasiPembayaran();
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("Petugas | ID: " + getIdPengguna()
                + " | Nama: " + getNama()
                + " | Username: " + getUsername()
                + " | Jabatan: " + jabatan);
    }

    public String getJabatan() { return jabatan; }
    public void setJabatan(String jabatan) { this.jabatan = jabatan; }
    
}
