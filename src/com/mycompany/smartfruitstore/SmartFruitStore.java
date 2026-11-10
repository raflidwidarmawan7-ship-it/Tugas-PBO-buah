package com.rafli.smartfruitstore;

import java.util.InputMismatchException;
import java.util.Scanner;

public class SmartFruitStore {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TokoBuah toko = new TokoBuah("Smart Fruit Store Rafli");

        toko.bukaToko();
        toko.muatDataDariFile();

        boolean isRunning = true;

        while (isRunning) {
            System.out.println("\n=== MENU UTAMA TOKO BUAH ===");
            System.out.println("1. Tambah Data Buah");
            System.out.println("2. Lihat Daftar Buah");
            System.out.println("3. Cari Buah (Demo Exception)");
            System.out.println("4. Manajemen Pelanggan (HashMap)");
            System.out.println("5. Transaksi Pembelian (Association)");
            System.out.println("6. Baca Log Transaksi (File I/O Teks)");
            System.out.println("7. Simpan & Keluar");
            System.out.print("Pilih Menu: ");

            try {
                int pilihan = scanner.nextInt();
                scanner.nextLine();

                switch (pilihan) {
                    case 1 -> {
                        System.out.print("Kode Buah: ");
                        String kode = scanner.nextLine();
                        System.out.print("Nama Buah: ");
                        String nama = scanner.nextLine();
                        System.out.print("Harga per Kg: ");
                        double harga = scanner.nextDouble();
                        scanner.nextLine();

                        toko.tambahBuah(new Buah(kode, nama, harga));
                    }
                    case 2 ->
                        toko.lihatSemuaBuah();
                    case 3 -> {
                        System.out.print("Masukkan Nama Buah yang dicari: ");
                        String keyword = scanner.nextLine();

                        try {
                            toko.cariBuah(keyword);
                        } catch (BuahTidakDitemukanException e) {
                            System.out.println("Peringatan: " + e.getMessage());
                        } finally {
                            System.out.println("-> Sesi pencarian selesai dieksekusi.");
                        }
                    }
                    case 4 -> {
                        System.out.println("\n-- Kelola Pelanggan --");
                        System.out.println("1. Tambah Pelanggan Baru");
                        System.out.println("2. Cari Pelanggan via ID");
                        System.out.println("3. Lihat Semua Pelanggan");
                        System.out.print("Pilih: ");
                        int menuP = scanner.nextInt();
                        scanner.nextLine();

                        if (menuP == 1) {
                            System.out.print("Masukkan ID Pelanggan: ");
                            String id = scanner.nextLine();
                            System.out.print("Masukkan Nama: ");
                            String nama = scanner.nextLine();
                            toko.tambahPelanggan(new Pelanggan(id, nama));
                        } else if (menuP == 2) {
                            System.out.print("Masukkan ID yang dicari: ");
                            toko.cariPelanggan(scanner.nextLine());
                        } else if (menuP == 3) {
                            toko.lihatSemuaPelanggan();
                        }
                    }
                    case 5 -> {
                        System.out.println("\n-- Sistem Transaksi --");
                        System.out.print("Masukkan ID Pelanggan: ");
                        String inputId = scanner.nextLine();
                        Pelanggan p = toko.getPelanggan(inputId);

                        if (p == null) {
                            System.out.println("Gagal: Pelanggan belum terdaftar!");
                        } else if (toko.getJumlahBuah() == 0) {
                            System.out.println("Gagal: Belum ada buah di sistem.");
                        } else {
                            toko.lihatSemuaBuah();
                            System.out.print("Pilih Nomor Buah (1-" + toko.getJumlahBuah() + "): ");
                            int noBuah = scanner.nextInt() - 1;
                            System.out.print("Berat (Kg): ");
                            double berat = scanner.nextDouble();
                            scanner.nextLine();

                            if (noBuah >= 0 && noBuah < toko.getJumlahBuah()) {
                                Buah item = toko.getBuah(noBuah);

                                TransaksiPembelian.prosesBeli(p, item, berat);
                            } else {
                                System.out.println("Nomor buah tidak valid!");
                            }
                        }
                    }
                    case 6 ->
                        toko.bacaLogTransaksi();
                    case 7 -> {
                        System.out.println("Menyimpan sesi ke database internal...");
                        toko.simpanDataKeFile();
                        System.out.println("Terima kasih telah berbelanja di Smart Fruit Store!");
                        isRunning = false;
                    }
                    default ->
                        System.out.println("Pilihan tidak valid.");
                }
            } catch (InputMismatchException e) {
                System.out.println("\n[FATAL ERROR] Input tidak valid! Anda harus memasukkan angka.");
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("\n[ERROR SISTEM] Terjadi kegagalan: " + e.getMessage());
            }
        }
        scanner.close();
    }
}
