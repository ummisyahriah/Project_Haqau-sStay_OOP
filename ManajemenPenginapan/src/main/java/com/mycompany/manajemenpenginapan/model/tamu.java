/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.manajemenpenginapan.model;

public class tamu {

    private String idTamu;
    private String namaTamu;
    private String noHp;
    private String alamat;

    public tamu(String idTamu, String namaTamu, String noHp, String alamat) {
        this.idTamu = idTamu;
        this.namaTamu = namaTamu;
        this.noHp = noHp;
        this.alamat = alamat;
    }

    // Mengisi data tamu (data datang dari form di UI lewat controller)
    public void inputDataTamu(String namaTamu, String noHp, String alamat) {
        this.namaTamu = namaTamu;
        this.noHp = noHp;
        this.alamat = alamat;
    }

    // Mengubah data tamu yang sudah ada
    public void ubahDataTamu(String namaTamu, String noHp, String alamat) {
        this.namaTamu = namaTamu;
        this.noHp = noHp;
        this.alamat = alamat;
    }

    public void tampilkanInfoTamu() {
        System.out.println("Tamu | ID: " + idTamu + " | Nama: " + namaTamu
                + " | No HP: " + noHp + " | Alamat: " + alamat);
    }

    public String getIdTamu() { return idTamu; }
    public void setIdTamu(String idTamu) { this.idTamu = idTamu; }

    public String getNamaTamu() { return namaTamu; }
    public void setNamaTamu(String namaTamu) { this.namaTamu = namaTamu; }

    public String getNoHp() { return noHp; }
    public void setNoHp(String noHp) { this.noHp = noHp; }

    public String getAlamat() { return alamat; }
    public void setAlamat(String alamat) { this.alamat = alamat; }
}
