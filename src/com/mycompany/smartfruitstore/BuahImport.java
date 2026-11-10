package com.mycompany.smartfruitstore;

public class BuahImport extends Buah implements DapatDikupas {
    private String negaraAsal;
    
    public BuahImport(String kodeBuah, String namaBuah, double hargaPerKg, String negaraAsal) throws Exception {
        super(kodeBuah, namaBuah, hargaPerKg);
        this.negaraAsal = negaraAsal;
    }
    
    @Override
    public void tampilkanInfo() {
        System.out.printf("[Import]  Kode: %-5s | Nama: %-10s | Harga: Rp%-7.0f | Negara: %s\n",
                super.getKodeBuah(), super.getNamaBuah(), super.getHargaPerKg(), this.negaraAsal);
    }
    
    @Override
    public void caraKonsumsi() {
        System.out.println("-> Cara Konsumsi: Sebaiknya dikupas terlebih dahulu sebelum dikonsumsi.");
    }
    
    @Override
    public void hitungMasaKedaluwarsa() {
        System.out.println("-> Aturan Kedaluwarsa: Tahan 14 hari di dalam lemari pendingin.");
    }
    
    @Override
    public void prosesKupas() {
        System.out.println("-> [PROSES KUPAS] Menggunakan pisau tajam untuk mengupas kulit buah import.");
    }
}