/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.perpus;

/**
 *
 * @author Randika Fauzy
 */
import java.util.Scanner;

public class Perpus {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        String[] buku = {
            "Laskar Pelangi", 
            "7 Minutes in Heaven",
            "Cara mudah menjadi kaya", 
            "Solo Leveling", 
            "Cantik Itu Luka"
        };

        boolean[] statusPinjam = new boolean[buku.length];

        boolean berjalan = true;

        while (berjalan) {
            System.out.println("\n=== MENU PERPUSTAKAAN ===");
            System.out.println("1. Lihat Daftar Buku");
            System.out.println("2. Pinjam Buku");
            System.out.println("3. Kembalikan Buku");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");

            int menu = input.nextInt();

            switch (menu) {
                case 1: // LIHAT DAFTAR
                    System.out.println("\n-- Daftar Buku --");
                    for (int i = 0; i < buku.length; i++) {
                        // Cek status di array statusPinjam
                        String status = statusPinjam[i] ? "[Dipinjam]" : "[Tersedia]";
                        System.out.println((i + 1) + ". " + buku[i] + " " + status);
                    }
                    break;

                case 2: // PINJAM
                    System.out.println("\n-- Pinjam Buku --");
                    for (int i = 0; i < buku.length; i++) {
                        String status = statusPinjam[i] ? "[Dipinjam]" : "[Tersedia]";
                        System.out.println((i + 1) + ". " + buku[i] + " " + status);
                    }
                    System.out.print("Pilih nomor buku: ");
                    int pilihPinjam = input.nextInt();
                    int indexPinjam = pilihPinjam - 1;

                    if (pilihPinjam > 0 && pilihPinjam <= buku.length) {
                        // Cek apakah statusnya sudah true (sedang dipinjam)
                        if (statusPinjam[indexPinjam] == true) {
                            System.out.println("Maaf, buku ini sedang dipinjam orang lain.");
                        } else {
                            // Ubah status menjadi true
                            statusPinjam[indexPinjam] = true;
                            System.out.println("Buku berhasil dipinjam!");
                        }
                    } else {
                        System.out.println("Nomor buku tidak valid!");
                    }
                    break;

                case 3: // KEMBALI
                    System.out.println("\n-- Kembalikan Buku --");
                    System.out.print("Masukkan nomor buku yang dikembalikan: ");
                    int pilihKembali = input.nextInt();
                    int indexKembali = pilihKembali - 1;
                    
                    if (pilihKembali > 0 && pilihKembali <= buku.length) {
                        // Cek apakah statusnya false (memang ada di rak)
                        if (statusPinjam[indexKembali] == false) {
                            System.out.println("Buku ini tidak sedang dipinjam (sudah ada di rak).");
                        } else {
                            // Ubah status menjadi false (kembali tersedia)
                            statusPinjam[indexKembali] = false;
                            System.out.println("Buku berhasil dikembalikan!");
                        }
                    } else {
                        System.out.println("Nomor buku tidak valid!");
                    }
                    break;

                case 4: // KELUAR
                    System.out.println("Program selesai.");
                    berjalan = false;
                    break;

                default:
                    System.out.println("Menu tidak tersedia.");
            }
        }
    }
}