/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.manajemenpenginapan.model;

/**
 *
 * @author Ummi Syahriah
 */
public class kamarDeluxe extends kamar {

    private String fasilitas;
    private String tipeBed;
    private String layananTambahan;

    public kamarDeluxe(String idKamar, String nomorKamar, int hargaPerHari, int kapasitas,
                       String statusKamar, String fasilitas, String tipeBed, String layananTambahan) {
        super(idKamar, nomorKamar, hargaPerHari, kapasitas, statusKamar);
        this.fasilitas = fasilitas;
        this.tipeBed = tipeBed;
        this.layananTambahan = layananTambahan;
    }

    @Override
    public int hitungHarga(int durasi) {
        return getHargaPerHari() * durasi;
    }

    @Override
    public String getTipeKamar() {
        return "Deluxe";
    }

    @Override
    public void tampilkanInfoKamar() {
        super.tampilkanInfoKamar();
        System.out.println("   Tipe: Deluxe | Fasilitas: " + fasilitas + " | Bed: " + tipeBed
                + " | Layanan tambahan: " + layananTambahan);
    }

    public String getFasilitas() { return fasilitas; }
    public void setFasilitas(String fasilitas) { this.fasilitas = fasilitas; }

    public String getTipeBed() { return tipeBed; }
    public void setTipeBed(String tipeBed) { this.tipeBed = tipeBed; }

    public String getLayananTambahan() { return layananTambahan; }
    public void setLayananTambahan(String layananTambahan) { this.layananTambahan = layananTambahan; }
}
