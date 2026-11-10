package com.mycompany.smartfruitstore;

import java.util.ArrayList;
import java.util.HashMap;

public class TokoBuah {
    private String namaToko;
    private Etalase etalaseUtama;
    private ArrayList<Buah> daftarBuah;
    private HashMap<String, Pelanggan> dataPelanggan;
    
    public TokoBuah(String namaToko) {
        this.namaToko = namaToko;
        this.etalaseUtama = new Etalase("Etalase Depan", 100);
        this.daftarBuah = new ArrayList<>();
        this.dataPelanggan = new HashMap<>();
    }
    
    public void bukaToko() {
        System.out.println("\n*** Sistem " + this.namaToko + " Diinisialisasi ***");
        etalaseUtama.nyalakanPendingin();
    }
    
    public void tambahBuah(Buah b) {
        daftarBuah.add(b);
        System.out.println("Sukses! Buah ditambahkan. (Total: " + daftarBuah.size() + ")");
    }
    
    public void lihatSemuaBuah() {
        if (daftarBuah.isEmpty()) {
            System.out.println("Belum ada buah yang tersimpan.");
            return;
        }
        for (int i = 0; i < daftarBuah.size(); i++) {
            System.out.print((i + 1) + ". ");
            daftarBuah.get(i).tampilkanInfo();
        }
    }
    
    public void cariBuah(String nama) throws BuahTidakDitemukanException {
        System.out.println("Mencari Buah: " + nama);
        boolean ditemukan = false;
        for (Buah b : daftarBuah) {
            if (b.getNamaBuah().equalsIgnoreCase(nama)) {
                System.out.println("-> Ditemukan!");
                b.tampilkanInfo();
                ditemukan = true;
                break;
            }
        }
        if (!ditemukan) {
            throw new BuahTidakDitemukanException("Buah dengan nama '" + nama + "' tidak ditemukan di toko!");
        }
    }
    
    public void tambahPelanggan(Pelanggan p) {
        dataPelanggan.put(p.getId(), p);
        System.out.println("Sukses! Pelanggan berhasil ditambahkan.");
    }
    
    public void cariPelanggan(String id) {
        Pelanggan p = dataPelanggan.get(id);
        if (p != null) {
            System.out.println("-> Pelanggan Ditemukan: " + p.getNama());
        } else {
            System.out.println("-> Pelanggan dengan ID " + id + " tidak ditemukan.");
        }
    }
    
    public void lihatSemuaPelanggan() {
        if (dataPelanggan.isEmpty()) {
            System.out.println("Belum ada data pelanggan.");
            return;
        }
        for (Pelanggan p : dataPelanggan.values()) {
            p.tampilkanPelanggan();
        }
    }
}