package com.mycompany.smartfruitstore;

import java.util.Scanner;

public class SmartFruitStore {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TokoBuah toko = new TokoBuah("Smart Fruit Store Nusantara");
        toko.bukaToko();

        int pilihan = 0;
        do {
            System.out.println("\n--- MENU UTAMA ---");
            System.out.println("1. Tambah Buah Baru");
            System.out.println("2. Lihat Semua Buah");
            System.out.println("3. Cari Buah");
            System.out.println("4. Kelola Pelanggan");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            
            if (scanner.hasNextInt()) {
                pilihan = scanner.nextInt();
                scanner.nextLine(); // clear buffer
            } else {
                scanner.nextLine();
                System.out.println("Input tidak valid. Masukkan angka.");
                continue;
            }

            switch (pilihan) {
                case 1 -> {
                    System.out.print("Masukkan Kode Buah: ");
                    String kode = scanner.nextLine();
                    System.out.print("Masukkan Nama Buah: ");
                    String nama = scanner.nextLine();
                    System.out.print("Masukkan Harga per Kg: ");
                    double harga = scanner.nextDouble();
                    scanner.nextLine();

                    System.out.println("Pilih Jenis Buah:");
                    System.out.println("1. Buah Lokal");
                    System.out.println("2. Buah Import");
                    System.out.println("3. Buah Eksotis");
                    System.out.print("Pilihan (1/2/3): ");
                    int jenis = scanner.nextInt();
                    scanner.nextLine();

                    try {
                        if (jenis == 1) {
                            System.out.print("Masukkan Daerah Asal: ");
                            String asal = scanner.nextLine();
                            toko.tambahBuah(new BuahLokal(kode, nama, harga, asal));
                        } else if (jenis == 2) {
                            System.out.print("Masukkan Negara Asal: ");
                            String negara = scanner.nextLine();
                            toko.tambahBuah(new BuahImport(kode, nama, harga, negara));
                        } else if (jenis == 3) {
                            System.out.print("Masukkan Status Kelangkaan: ");
                            String langka = scanner.nextLine();
                            toko.tambahBuah(new BuahEksotis(kode, nama, harga, langka));
                        } else {
                            System.out.println("Jenis buah tidak valid!");
                        }
                    } catch (Exception e) {
                        System.out.println("Error saat membuat objek buah: " + e.getMessage());
                    }
                }
                case 2 -> toko.lihatSemuaBuah();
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
                        String namaP = scanner.nextLine();
                        toko.tambahPelanggan(new Pelanggan(id, namaP));
                    } else if (menuP == 2) {
                        System.out.print("Masukkan ID yang dicari: ");
                        toko.cariPelanggan(scanner.nextLine());
                    } else if (menuP == 3) {
                        toko.lihatSemuaPelanggan();
                    }
                }
                case 5 -> System.out.println("Terima kasih telah menggunakan sistem Smart Fruit Store!");
                default -> System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 5);
        
        scanner.close();
    }
}