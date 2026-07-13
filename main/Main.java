package main;

import database.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;                                                                                                                                                                                                                                                                         
import java.sql.SQLException;
import java.util.Scanner;
import service.BookService;
import service.LoanService;

public class Main {

    static Scanner input = new Scanner(System.in);

    static BookService bookService = new BookService();
    static LoanService loanService = new LoanService();

    public static void main(String[] args) {

        DatabaseConnection.getConnection();

        int pilih;

        do {

            System.out.println("\n==============================");
            System.out.println("   APLIKASI PERPUSTAKAAN CLI");
            System.out.println("==============================");
            System.out.println("1. Menu Buku");
            System.out.println("2. Menu Peminjaman");
            System.out.println("3. Menu Laporan");
            System.out.println("0. Keluar");
            System.out.print("Pilih Menu : ");

            pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {

                case 1:
                    menuBuku();
                    break;

                case 2:
                    menuPeminjaman();
                    break;

                case 3:
                    menuLaporan();
                    break;

                case 0:
                    System.out.println("Terima kasih.");
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia.");

            }

        } while (pilih != 0);

    }

    // ==========================
    // MENU BUKU
    // ==========================

    public static void menuBuku() {

        int pilih;

        do {

            System.out.println("\n===== MENU BUKU =====");
            System.out.println("1. Tambah Buku");
            System.out.println("2. Lihat Daftar Buku");
            System.out.println("0. Kembali");
            System.out.print("Pilih : ");

            pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {

                case 1:
                    bookService.tambahBuku();
                    break;

                case 2:
                    bookService.lihatBuku();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Pilihan salah.");

            }

        } while (pilih != 0);

    }

    // ==========================
    // MENU PEMINJAMAN
    // ==========================

    public static void menuPeminjaman() {

        int pilih;

        do {

            System.out.println("\n===== MENU PEMINJAMAN =====");
            System.out.println("1. Pinjam Buku");
            System.out.println("2. Kembalikan Buku");
            System.out.println("0. Kembali");
            System.out.print("Pilih : ");

            pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {

                case 1:
                    loanService.pinjamBuku();
                    break;

                case 2:
                    loanService.kembalikanBuku();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Pilihan salah.");

            }

        } while (pilih != 0);

    }

    // ==========================
    // MENU LAPORAN
    // ==========================

    public static void menuLaporan() {

        int pilih;

        do {

            System.out.println("\n===== MENU LAPORAN =====");
            System.out.println("1. Lihat Buku Tersedia");
            System.out.println("2. Lihat Riwayat Peminjaman");
            System.out.println("0. Kembali");
            System.out.print("Pilih : ");

            pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {

                case 1:
                    tampilBukuTersedia();
                    break;

                case 2:
                    loanService.lihatRiwayat();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Pilihan salah.");

            }

        } while (pilih != 0);

    }

    // ==========================
    // VIEW
    // ==========================

    public static void tampilBukuTersedia() {

        try {

            Connection conn = DatabaseConnection.getConnection();

            String sql = "SELECT * FROM v_buku_tersedia";

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n===== BUKU TERSEDIA =====");

            while (rs.next()) {

                System.out.println("--------------------------------");
                System.out.println("ID      : " + rs.getInt("id_buku"));
                System.out.println("Judul   : " + rs.getString("judul"));
                System.out.println("Penulis : " + rs.getString("penulis"));
                System.out.println("Stok    : " + rs.getInt("stok"));

            }

            rs.close();
            ps.close();
            conn.close();

        } catch (SQLException e) {

            System.out.println(e.getMessage());

        }

    }

} 