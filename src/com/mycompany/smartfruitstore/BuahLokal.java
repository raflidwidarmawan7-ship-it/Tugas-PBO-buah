package com.mycompany.smartfruitstore;

public class BuahLokal extends Buah implements DapatDibuatJus {
    private String daerahAsal;
    
    public BuahLokal(String kodeBuah, String namaBuah, double hargaPerKg, String daerahAsal) throws Exception {
        super(kodeBuah, namaBuah, hargaPerKg);
        this.daerahAsal = daerahAsal;
    }
    
    @Override
    public void tampilkanInfo() {
        System.out.printf("[Lokal]   Kode: %-5s | Nama: %-10s | Harga: Rp%-7.0f | Asal: %s\n",
                super.getKodeBuah(), super.getNamaBuah(), super.getHargaPerKg(), this.daerahAsal);
    }
    
    @Override
    public void caraKonsumsi() {
        System.out.println("-> Cara Konsumsi: Cuci bersih, bisa langsung dimakan beserta kulitnya.");
    }
    
    @Override
    public void hitungMasaKedaluwarsa() {
        System.out.println("-> Aturan Kedaluwarsa: Tahan 7 hari di suhu ruangan.");
    }
    
    @Override
    public void buatJus(int sendokGula) {
        System.out.println("-> [PROSES JUS] Buah lokal di-blend dengan " + sendokGula + " sendok gula.");
    }
}