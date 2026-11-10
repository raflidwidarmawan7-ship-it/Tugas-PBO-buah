package com.mycompany.smartfruitstore;

public class Etalase {
    private String namaEtalase;
    private int kapasitas;
    
    public Etalase(String namaEtalase, int kapasitas) {
        this.namaEtalase = namaEtalase;
        this.kapasitas = kapasitas;
    }
    
    public void nyalakanPendingin() {
        System.out.println("-> Pendingin pada " + namaEtalase + " (Kapasitas: " + kapasitas + " kg) berhasil dinyalakan.");
    }
}