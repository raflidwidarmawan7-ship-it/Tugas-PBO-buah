package com.mycompany.smartfruitstore;

import java.io.FileWriter;
import java.io.IOException;

public class TransaksiPembelian {

    public static void prosesBeli(Pelanggan pelanggan, Buah buah, double berat) {
        System.out.println("\n===== NOTA PEMBELIAN =====");
        System.out.println("Pelanggan : " + pelanggan.getNama() + " (" + pelanggan.getIdPelanggan() + ")");
        System.out.println("Item      : " + buah.getNamaBuah());
        System.out.println("Berat     : " + berat + " Kg");
        System.out.println("Status    : Berhasil dicatat.");
        System.out.println("==========================");

        try (FileWriter pipaTulis = new FileWriter("log_transaksi.txt", true)) {
            String log = "Pembeli: " + pelanggan.getNama() + " | Membeli: " + buah.getNamaBuah() + " | Berat: " + berat + " Kg\n";
            pipaTulis.write(log);
        } catch (IOException e) {
            System.out.println("Peringatan: Gagal menulis log transaksi. " + e.getMessage());
        }
    }
}
