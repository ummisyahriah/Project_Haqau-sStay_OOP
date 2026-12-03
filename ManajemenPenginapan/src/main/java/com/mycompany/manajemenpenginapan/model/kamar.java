/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.manajemenpenginapan.model;

/**
 *
 * @author Ummi Syahriah
 */
public abstract class kamar implements kalkulasiHarga {

    private String idKamar;
    private String nomorKamar;
    private int hargaPerHari;
    private int kapasitas;
    private String statusKamar;   // contoh isi: "Tersedia" atau "Terisi"

    public kamar(String idKamar, String nomorKamar, int hargaPerHari, int kapasitas, String statusKamar) {
        this.idKamar = idKamar;
        this.nomorKamar = nomorKamar;
        this.hargaPerHari = hargaPerHari;
        this.kapasitas = kapasitas;
        this.statusKamar = statusKamar;
    }

    public void ubahStatus(String statusBaru) {
        this.statusKamar = statusBaru;
    }

    public void tampilkanInfoKamar() {
        System.out.println("Kamar " + nomorKamar + " | ID: " + idKamar
                + " | Harga/hari: " + hargaPerHari
                + " | Kapasitas: " + kapasitas
                + " | Status: " + statusKamar);
    }

    // Tambahan (tidak ada di UML): dipakai kolom "Tipe Kamar" di tabel UI dan DAO
    public abstract String getTipeKamar();

    public String getIdKamar() { return idKamar; }
    public void setIdKamar(String idKamar) { this.idKamar = idKamar; }

    public String getNomorKamar() { return nomorKamar; }
    public void setNomorKamar(String nomorKamar) { this.nomorKamar = nomorKamar; }

    public int getHargaPerHari() { return hargaPerHari; }
    public void setHargaPerHari(int hargaPerHari) { this.hargaPerHari = hargaPerHari; }

    public int getKapasitas() { return kapasitas; }
    public void setKapasitas(int kapasitas) { this.kapasitas = kapasitas; }

    public String getStatusKamar() { return statusKamar; }
    public void setStatusKamar(String statusKamar) { this.statusKamar = statusKamar; }
}
