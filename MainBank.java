/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mainbank;

import java.util.Scanner;

/**
 *
 * @author EBY
 */
public class MainBank {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input awal
        System.out.println("=== SISTEM REKENING BANK ===");
        System.out.print("Masukkan Nama Nasabah: ");
        String nama = input.nextLine();

        System.out.print("Masukkan Nomor Rekening: ");
        String norek = input.nextLine();

        System.out.print("Masukkan Saldo Awal: ");
        int saldo = input.nextInt();

        // Membuat objek
        RekeningBank rekening = new RekeningBank(nama, norek, saldo);

        int pilihan;

        // Menu interaktif
        do {
            System.out.println("\n===== MENU BANK =====");
            System.out.println("1. Aktifkan Rekening");
            System.out.println("2. Setor Uang");
            System.out.println("3. Tarik Uang");
            System.out.println("4. Cek Saldo");
            System.out.println("5. Info Rekening");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    rekening.aktifkanRekening();
                    break;
                case 2:
                    System.out.print("Masukkan jumlah setor: ");
                    int setor = input.nextInt();
                    rekening.setorUang(setor);
                    break;
                case 3:
                    System.out.print("Masukkan jumlah tarik: ");
                    int tarik = input.nextInt();
                    rekening.tarikUang(tarik);
                    break;
                case 4:
                    rekening.cekSaldo();
                    break;
                case 5:
                    rekening.tampilkanInfo();
                    break;
                case 0:
                    System.out.println("Terima kasih!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }

        } while (pilihan != 0);

        input.close();
    }
}