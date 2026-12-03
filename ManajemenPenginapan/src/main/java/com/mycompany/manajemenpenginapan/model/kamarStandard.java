/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.manajemenpenginapan.model;

/**
 *
 * @author Ummi Syahriah
 */
public class kamarStandard extends kamar {

    private String fasilitas;
    private String tipeBed;

    public kamarStandard(String idKamar, String nomorKamar, int hargaPerHari, int kapasitas,
                         String statusKamar, String fasilitas, String tipeBed) {
        super(idKamar, nomorKamar, hargaPerHari, kapasitas, statusKamar);
        this.fasilitas = fasilitas;
        this.tipeBed = tipeBed;
    }

    // Wajib ditulis karena Kamar (lewat interface) menjanjikan method ini
    @Override
    public int hitungHarga(int durasi) {
        return getHargaPerHari() * durasi;
    }

    @Override
    public String getTipeKamar() {
        return "Standard";
    }

    @Override
    public void tampilkanInfoKamar() {
        super.tampilkanInfoKamar();   // pakai dulu info umum dari Kamar
        System.out.println("   Tipe: Standard | Fasilitas: " + fasilitas + " | Bed: " + tipeBed);
    }

    public String getFasilitas() { return fasilitas; }
    public void setFasilitas(String fasilitas) { this.fasilitas = fasilitas; }

    public String getTipeBed() { return tipeBed; }
    public void setTipeBed(String tipeBed) { this.tipeBed = tipeBed; }
}

