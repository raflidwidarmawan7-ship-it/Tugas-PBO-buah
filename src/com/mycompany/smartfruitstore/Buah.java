package com.mycompany.smartfruitstore;

import java.io.Serializable;
import java.time.LocalDate;

public abstract class Buah implements Serializable {
    private static final long serialVersionUID = 1L;
    
    protected String kodeBuah;
    protected String namaBuah;
    protected double hargaPerKg;

   
    protected String kategori = "Buah Segar";
    protected LocalDate tanggalMasuk;
    protected String catatan = "-";
    protected boolean tersedia = true;
    
    public Buah(String kodeBuah, String namaBuah, double hargaPerKg) throws Exception {
        if (hargaPerKg <= 0) {
            throw new IllegalArgumentException("Harga buah per Kg harus lebih dari Rp 0!");
        }
        this.kodeBuah = kodeBuah;
        this.namaBuah = namaBuah;
        this.hargaPerKg = hargaPerKg;
    }
    
    public String getKodeBuah() { return kodeBuah; }
    public String getNamaBuah() { return namaBuah; }
    public double getHargaPerKg() { return hargaPerKg; }

    public String getKategori() { return (kategori == null) ? "Buah Segar" : kategori; }
    public void setKategori(String kategori) { this.kategori = kategori; }

    public LocalDate getTanggalMasuk() { return tanggalMasuk; }
    public void setTanggalMasuk(LocalDate tanggalMasuk) { this.tanggalMasuk = tanggalMasuk; }

    public String getCatatan() { return (catatan == null || catatan.isBlank()) ? "-" : catatan; }
    public void setCatatan(String catatan) { this.catatan = catatan; }

    public boolean isTersedia() { return tersedia; }
    public void setTersedia(boolean tersedia) { this.tersedia = tersedia; }
    
    public void tampilkanInfo() {
        System.out.println(getInfoTeks());
    }

    public String getInfoTeks() {
        return String.format("Kode: %-5s | Buah: %-15s | Harga/Kg: Rp %,.0f",
                this.kodeBuah, this.namaBuah, this.hargaPerKg);
    }

    public String getDetailLengkap() {
        String tgl = (tanggalMasuk != null) ? tanggalMasuk.toString() : "-";
        String status = tersedia ? "Tersedia untuk dijual" : "Stok Habis / Tidak Tersedia";
        return getInfoTeks()
                + "\nKategori      : " + getKategori()
                + "\nTanggal Masuk : " + tgl
                + "\nStatus Stok   : " + status
                + "\nCatatan       : " + getCatatan();
    }
    
    public abstract void caraKonsumsi();
    public abstract void hitungMasaKedaluwarsa();
}