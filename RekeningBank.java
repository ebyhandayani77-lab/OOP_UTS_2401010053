/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mainbank;

/**
 *
 * @author EBY
 */
public class RekeningBank {
    // Property (Encapsulation)
    private String namaNasabah;
    private String nomorRekening;
    private int saldo;
    private boolean statusAktif;

    // Constructor
    public RekeningBank(String namaNasabah, String nomorRekening, int saldo) {
        this.namaNasabah = namaNasabah;
        this.nomorRekening = nomorRekening;
        this.saldo = saldo;
        this.statusAktif = false;
    }

    // Method 1: Aktifkan rekening
    public void aktifkanRekening() {
        statusAktif = true;
        System.out.println("Rekening berhasil diaktifkan.");
    }

    // Method 2: Setor uang
    public void setorUang(int jumlah) {
        if (statusAktif) {
            saldo += jumlah;
            System.out.println("Berhasil setor. Saldo sekarang: " + saldo);
        } else {
            System.out.println("Rekening belum aktif!");
        }
    }

    // Method 3: Tarik uang
    public void tarikUang(int jumlah) {
        if (statusAktif) {
            if (jumlah <= saldo) {
                saldo -= jumlah;
                System.out.println("Berhasil tarik. Saldo sekarang: " + saldo);
            } else {
                System.out.println("Saldo tidak cukup!");
            }
        } else {
            System.out.println("Rekening belum aktif!");
        }
    }

    // Method 4: Cek saldo
    public void cekSaldo() {
        System.out.println("Saldo saat ini: " + saldo);
    }

    // Method tambahan
    public void tampilkanInfo() {
        System.out.println("\n=== INFO REKENING ===");
        System.out.println("Nama Nasabah   : " + namaNasabah);
        System.out.println("No Rekening    : " + nomorRekening);
        System.out.println("Saldo          : " + saldo);
        System.out.println("Status         : " + (statusAktif ? "Aktif" : "Belum Aktif"));
    }
}
