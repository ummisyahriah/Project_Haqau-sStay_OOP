/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.manajemenpenginapan.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class reservasi {

    private String idReservasi;
    private LocalDate tanggalCheckin;
    private LocalDate tanggalCheckout;
    private int jumlahTamu;
    private int totalHarga;
    private String statusReservasi;   // "Menunggu Konfirmasi" / "Terkonfirmasi" / "Dibatalkan"

    // Asosiasi (sesuai garis di UML)
    private tamu tamu;                // 1 reservasi = tepat 1 tamu (one-to-one, perintah dosen)
    private kamar kamar;              // 1 reservasi = tepat 1 kamar
    private pembayaran pembayaran;    // komposisi: 0..1, boleh null kalau belum bayar

    public reservasi(String idReservasi, tamu tamu, kamar kamar, LocalDate tanggalCheckin,
                     LocalDate tanggalCheckout, int jumlahTamu) {
        this.idReservasi = idReservasi;
        this.tamu = tamu;
        this.kamar = kamar;
        this.tanggalCheckin = tanggalCheckin;
        this.tanggalCheckout = tanggalCheckout;
        this.jumlahTamu = jumlahTamu;
        this.statusReservasi = "Menunggu Konfirmasi";
    }

    // Membuat reservasi: cek data lalu hitung total harga
    public void buatReservasi() {
        if (!tanggalCheckout.isAfter(tanggalCheckin)) {
            throw new IllegalArgumentException("Tanggal check-out harus setelah check-in.");
        }
        if (jumlahTamu > kamar.getKapasitas()) {
            throw new IllegalArgumentException("Jumlah tamu melebihi kapasitas kamar.");
        }
        this.totalHarga = hitungTotalHarga();
        this.statusReservasi = "Menunggu Konfirmasi";
    }

    // Jumlah malam menginap
    public int hitungDurasi() {
        return (int) ChronoUnit.DAYS.between(tanggalCheckin, tanggalCheckout);
    }

    // Polimorfisme: kamar.hitungHarga() akan jalan sesuai tipe kamarnya (Standard/Deluxe)
    public int hitungTotalHarga() {
        return kamar.hitungHarga(hitungDurasi());
    }

    public void konfirmasiReservasi() {
        this.statusReservasi = "Terkonfirmasi";
        kamar.ubahStatus("Terisi");
    }

    public void batalkanReservasi() {
        this.statusReservasi = "Dibatalkan";
        kamar.ubahStatus("Tersedia");
    }

    public void tampilkanDetailReservasi() {
        System.out.println("Reservasi | ID: " + idReservasi
                + " | Tamu: " + tamu.getNamaTamu()
                + " | Kamar: " + kamar.getNomorKamar()
                + " | Check-in: " + tanggalCheckin
                + " | Check-out: " + tanggalCheckout
                + " | Jumlah tamu: " + jumlahTamu
                + " | Total: " + totalHarga
                + " | Status: " + statusReservasi);
    }

    public String getIdReservasi() { return idReservasi; }
    public void setIdReservasi(String idReservasi) { this.idReservasi = idReservasi; }

    public LocalDate getTanggalCheckin() { return tanggalCheckin; }
    public void setTanggalCheckin(LocalDate tanggalCheckin) { this.tanggalCheckin = tanggalCheckin; }

    public LocalDate getTanggalCheckout() { return tanggalCheckout; }
    public void setTanggalCheckout(LocalDate tanggalCheckout) { this.tanggalCheckout = tanggalCheckout; }

    public int getJumlahTamu() { return jumlahTamu; }
    public void setJumlahTamu(int jumlahTamu) { this.jumlahTamu = jumlahTamu; }

    public int getTotalHarga() { return totalHarga; }
    public void setTotalHarga(int totalHarga) { this.totalHarga = totalHarga; }

    public String getStatusReservasi() { return statusReservasi; }
    public void setStatusReservasi(String statusReservasi) { this.statusReservasi = statusReservasi; }

    public tamu getTamu() { return tamu; }
    public void setTamu(tamu tamu) { this.tamu = tamu; }

    public kamar getKamar() { return kamar; }
    public void setKamar(kamar kamar) { this.kamar = kamar; }

    public pembayaran getPembayaran() { return pembayaran; }
    public void setPembayaran(pembayaran pembayaran) { this.pembayaran = pembayaran; }
}

