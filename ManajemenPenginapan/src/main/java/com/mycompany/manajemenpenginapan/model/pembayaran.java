/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.manajemenpenginapan.model;

import java.time.LocalDate;

public class pembayaran {

    private String idPembayaran;
    private String idReservasi;
    private LocalDate tanggalPembayaran;
    private String metodePembayaran;
    private int jumlahBayar;
    private String statusPembayaran;   // "Menunggu Verifikasi" / "Terverifikasi"

    public pembayaran(String idPembayaran, String idReservasi, LocalDate tanggalPembayaran,
                      String metodePembayaran, int jumlahBayar, String statusPembayaran) {
        this.idPembayaran = idPembayaran;
        this.idReservasi = idReservasi;
        this.tanggalPembayaran = tanggalPembayaran;
        this.metodePembayaran = metodePembayaran;
        this.jumlahBayar = jumlahBayar;
        this.statusPembayaran = statusPembayaran;
    }

    // Mencatat pembayaran: tanggal = hari ini, status menunggu verifikasi petugas
    public void prosesPembayaran() {
        this.tanggalPembayaran = LocalDate.now();
        this.statusPembayaran = "Menunggu Verifikasi";
    }

    // Kembalian = uang yang dibayar - total harga reservasi
    // Hasil negatif berarti pembayaran masih kurang
    public int hitungKembalian(int totalHarga) {
        return jumlahBayar - totalHarga;
    }

    // Aturan sederhana: sah bila ada uang masuk dan statusnya masih menunggu
    public boolean verifikasiPembayaran() {
        if (jumlahBayar > 0 && "Menunggu Verifikasi".equals(statusPembayaran)) {
            statusPembayaran = "Terverifikasi";
            return true;
        }
        return false;
    }

    public void tampilkanDetailPembayaran() {
        System.out.println("Pembayaran | ID: " + idPembayaran + " | Reservasi: " + idReservasi
                + " | Tanggal: " + tanggalPembayaran + " | Metode: " + metodePembayaran
                + " | Jumlah: " + jumlahBayar + " | Status: " + statusPembayaran);
    }

    public String getIdPembayaran() { return idPembayaran; }
    public void setIdPembayaran(String idPembayaran) { this.idPembayaran = idPembayaran; }

    public String getIdReservasi() { return idReservasi; }
    public void setIdReservasi(String idReservasi) { this.idReservasi = idReservasi; }

    public LocalDate getTanggalPembayaran() { return tanggalPembayaran; }
    public void setTanggalPembayaran(LocalDate tanggalPembayaran) { this.tanggalPembayaran = tanggalPembayaran; }

    public String getMetodePembayaran() { return metodePembayaran; }
    public void setMetodePembayaran(String metodePembayaran) { this.metodePembayaran = metodePembayaran; }

    public int getJumlahBayar() { return jumlahBayar; }
    public void setJumlahBayar(int jumlahBayar) { this.jumlahBayar = jumlahBayar; }

    public String getStatusPembayaran() { return statusPembayaran; }
    public void setStatusPembayaran(String statusPembayaran) { this.statusPembayaran = statusPembayaran; }
}
