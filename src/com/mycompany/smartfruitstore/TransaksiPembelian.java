package com.mycompany.smartfruitstore;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;

public class TransaksiPembelian {

    public static void prosesBeli(Pelanggan pelanggan, Buah buah, double berat) {
        prosesBeliGUI(pelanggan, buah, berat, LocalDate.now());
    }

    public static String prosesBeliGUI(Pelanggan pelanggan, Buah buah, double beratKg, LocalDate tanggalBeli) {
        double totalHarga = buah.getHargaPerKg() * beratKg;
        StringBuilder struk = new StringBuilder();
        struk.append("Pembeli     : ").append(pelanggan.getNama()).append(" (").append(pelanggan.getId()).append(")\n");
        struk.append("Item Buah   : ").append(buah.getNamaBuah()).append("\n");
        struk.append("Berat Beli  : ").append(beratKg).append(" Kg\n");
        struk.append(String.format("Total Bayar : Rp %,.0f\n", totalHarga));
        struk.append("Tanggal     : ").append(tanggalBeli).append("\n");

        if (buah instanceof DapatDikupas) {
            ((DapatDikupas) buah).prosesKupas();
            struk.append("Layanan     : Termasuk layanan pengupasan buah gratis.");
        } else {
            struk.append("Layanan     : Dikemas langsung dalam wadah segar.");
        }

        try (FileWriter pipaTulis = new FileWriter("log_transaksi.txt", true)) {
            String log = String.format("[%s] Pembeli: %s (%s) | Item: %s | Berat: %.1f Kg | Total: Rp %,.0f\n",
                    tanggalBeli, pelanggan.getNama(), pelanggan.getId(), buah.getNamaBuah(), beratKg, totalHarga);
            pipaTulis.write(log);
        } catch (IOException e) {
            struk.append("\n[Peringatan Log] Gagal menulis log_transaksi.txt: ").append(e.getMessage());
        }

        return struk.toString();
    }
}
