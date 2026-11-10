package com.rafli.smartfruitstore;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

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
                b.tampilkanInfo();
                ditemukan = true;
            }
        }
        if (!ditemukan) {
            throw new BuahTidakDitemukanException("Gagal: Buah '" + nama + "' tidak terdaftar di sistem!");
        }
    }

    public Buah getBuah(int index) {
        return daftarBuah.get(index);
    }

    public int getJumlahBuah() {
        return daftarBuah.size();
    }

    public void tambahPelanggan(Pelanggan p) {
        dataPelanggan.put(p.getIdPelanggan(), p);
        System.out.println("Berhasil menambahkan pelanggan!");
    }

    public void cariPelanggan(String id) {
        if (dataPelanggan.containsKey(id)) {
            System.out.println("Ditemukan! Nama: " + dataPelanggan.get(id).getNama());
        } else {
            System.out.println("Pelanggan dengan ID tersebut tidak terdaftar.");
        }
    }

    public void lihatSemuaPelanggan() {
        System.out.println("Total Pelanggan: " + dataPelanggan.size());
        for (String key : dataPelanggan.keySet()) {
            System.out.println("- ID: " + key + " | Nama: " + dataPelanggan.get(key).getNama());
        }
    }

    public Pelanggan getPelanggan(String id) {
        return dataPelanggan.get(id);
    }

    public void simpanDataKeFile() {
        try (ObjectOutputStream mesinPembeku = new ObjectOutputStream(new FileOutputStream("data_toko.dat"))) {
            mesinPembeku.writeObject(this.daftarBuah);
            mesinPembeku.writeObject(this.dataPelanggan);
            System.out.println("-> [SYSTEM LOG] Seluruh data berhasil disimpan (Serialization) ke Harddisk!");
        } catch (Exception e) {
            System.out.println("-> [SYSTEM ERROR] Gagal menyimpan data: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public void muatDataDariFile() {
        File cekFile = new File("data_toko.dat");
        if (!cekFile.exists()) {
            return;
        }

        try (ObjectInputStream mesinPembangkit = new ObjectInputStream(new FileInputStream(cekFile))) {
            this.daftarBuah = (ArrayList<Buah>) mesinPembangkit.readObject();
            this.dataPelanggan = (HashMap<String, Pelanggan>) mesinPembangkit.readObject();
            System.out.println("-> [SYSTEM LOG] Data sistem berhasil dimuat ulang dari penyimpanan.");
        } catch (Exception e) {
            System.out.println("-> [SYSTEM ERROR] Gagal memuat data: " + e.getMessage());
        }
    }

    public void bacaLogTransaksi() {
        System.out.println("\n--- Riwayat Log Transaksi ---");
        File fileLog = new File("log_transaksi.txt");
        if (!fileLog.exists()) {
            System.out.println("Belum ada log transaksi.");
            return;
        }
        try (Scanner mesinBaca = new Scanner(fileLog)) {
            while (mesinBaca.hasNextLine()) {
                System.out.println(mesinBaca.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.out.println("Gagal membuka file log.");
        }
    }
}
