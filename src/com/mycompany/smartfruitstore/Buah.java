package com.mycompany.smartfruitstore;

import java.io.Serializable;

public abstract class Buah implements Serializable {
    private static final long serialVersionUID = 1L;
    
    protected String kodeBuah;
    protected String namaBuah;
    protected double hargaPerKg;
    
    public Buah(String kodeBuah, String namaBuah, double hargaPerKg) throws Exception {
        if (hargaPerKg < 0) {
            throw new Exception("Harga buah tidak boleh minus!");
        }
        this.kodeBuah = kodeBuah;
        this.namaBuah = namaBuah;
        this.hargaPerKg = hargaPerKg;
    }
    
    public String getKodeBuah() { return kodeBuah; }
    public String getNamaBuah() { return namaBuah; }
    public double getHargaPerKg() { return hargaPerKg; }
    
    public void tampilkanInfo() {
        System.out.printf("Kode: %-5s | Buah: %-15s | Harga/Kg: Rp %,.0f\n", kodeBuah, namaBuah, hargaPerKg);
    }
    
    // Abstract method agar wajib di-override oleh class anak
    public abstract void caraKonsumsi();
    public abstract void hitungMasaKedaluwarsa();
}