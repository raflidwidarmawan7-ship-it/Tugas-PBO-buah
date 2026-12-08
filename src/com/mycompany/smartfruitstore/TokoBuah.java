package com.mycompany.smartfruitstore;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class TokoBuah {

    private String namaToko;
    private Etalase etalaseUtama;
    private ArrayList<Buah> daftarBuah;
    private HashMap<String, Pelanggan> dataPelanggan;
    private static final String FILE_DATA = "data_tokobuah.dat";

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

    public String getNamaToko() {
        return this.namaToko;
    }

    public void setNamaToko(String namaToko) {
        this.namaToko = namaToko;
    }

    public int getJumlahBuah() {
        return this.daftarBuah.size();
    }

    public int getJumlahPelanggan() {
        return this.dataPelanggan.size();
    }

    public boolean isIdPelangganTerdaftar(String id) {
        return dataPelanggan.containsKey(id);
    }

    public ArrayList<Buah> getDaftarBuah() {
        return this.daftarBuah;
    }

    public Buah getBuahInt(int index) {
        return this.daftarBuah.get(index);
    }

    public ArrayList<Pelanggan> getDaftarPelanggan() {
        return new ArrayList<>(this.dataPelanggan.values());
    }

    public Pelanggan getPelanggan(String id) {
        return this.dataPelanggan.get(id);
    }

    public void tambahBuah(Buah b) {
        daftarBuah.add(b);
    }

    public void hapusBuah(int index) {
        if (index < 0 || index >= daftarBuah.size()) {
            throw new IndexOutOfBoundsException("Indeks buah tidak valid.");
        }
        daftarBuah.remove(index);
    }

    public Buah cariBuahObjek(String nama) throws BuahTidakDitemukanException {
        for (Buah b : daftarBuah) {
            if (b.getNamaBuah().equalsIgnoreCase(nama.trim())) {
                return b;
            }
        }
        throw new BuahTidakDitemukanException("Buah dengan nama '" + nama + "' tidak terdaftar di sistem.");
    }

    public void tambahPelanggan(Pelanggan p) {
        dataPelanggan.put(p.getId(), p);
    }

    public String bacaLogTransaksiTeks() {
        File fileLog = new File("log_transaksi.txt");
        if (!fileLog.exists()) {
            return "Belum ada catatan transaksi pada log_transaksi.txt.";
        }
        StringBuilder sb = new StringBuilder();
        try (Scanner mesinBaca = new Scanner(fileLog)) {
            while (mesinBaca.hasNextLine()) {
                sb.append(mesinBaca.nextLine()).append("\n");
            }
        } catch (FileNotFoundException e) {
            return "Gagal membaca file log: " + e.getMessage();
        }
        return sb.toString();
    }

    public void simpanDataKeFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_DATA))) {
            oos.writeObject(daftarBuah);
            oos.writeObject(dataPelanggan);
        } catch (IOException e) {
            System.out.println("Gagal menyimpan data: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public void muatDataDariFile() {
        File file = new File(FILE_DATA);
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                daftarBuah = (ArrayList<Buah>) ois.readObject();
                dataPelanggan = (HashMap<String, Pelanggan>) ois.readObject();
                return;
            } catch (Exception e) {
                System.out.println("Gagal memuat file, membuat data awal...");
            }
        }

        try {
            BuahLokal b1 = new BuahLokal("L01", "Mangga Harumanis", 18000, "Indramayu");
            b1.setKategori("Buah Musiman");
            b1.setTanggalMasuk(LocalDate.now());
            b1.setCatatan("Manis matang pohon, cocok untuk jus.");

            BuahLokal b2 = new BuahLokal("L02", "Jeruk Medan", 22000, "Medan");
            b2.setKategori("Buah Sitrus");
            b2.setTanggalMasuk(LocalDate.now());

            BuahImport b3 = new BuahImport("I01", "Apel Fuji", 38000, "Jepang");
            b3.setKategori("Buah Premium");
            b3.setTanggalMasuk(LocalDate.now());

            BuahEksotis b4 = new BuahEksotis("E01", "Durian Musang King", 150000, "Sangat Langka");
            b4.setKategori("Buah Tropis");
            b4.setTanggalMasuk(LocalDate.now());

            tambahBuah(b1);
            tambahBuah(b2);
            tambahBuah(b3);
            tambahBuah(b4);

            tambahPelanggan(new Pelanggan("2517053023", "Rafli Dwi Darmawan", "rafli@unila.ac.id"));
        } catch (Exception e) {
            System.out.println("Error inisialisasi data awal: " + e.getMessage());
        }
    }
}
