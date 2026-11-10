package com.mycompany.smartfruitstore;

public class Pelanggan {
    private String idPelanggan;
    private String namaPelanggan;
    
    public Pelanggan(String idPelanggan, String namaPelanggan) {
        this.idPelanggan = idPelanggan;
        this.namaPelanggan = namaPelanggan;
    }
    
    public String getId() { return idPelanggan; }
    public String getNama() { return namaPelanggan; }
    
    public void tampilkanPelanggan() {
        System.out.println("ID: " + idPelanggan + " | Nama: " + namaPelanggan);
    }
}