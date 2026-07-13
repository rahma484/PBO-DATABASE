package service;

import database.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class LoanService {

    Scanner input = new Scanner(System.in);

    // ==========================
    // Pinjam Buku
    // ==========================
    public void pinjamBuku() {

        try {

            Connection conn = DatabaseConnection.getConnection();

            System.out.println("\n=== PINJAM BUKU ===");

            System.out.print("ID Buku     : ");
            int idBuku = input.nextInt();

            System.out.print("ID Anggota  : ");
            int idAnggota = input.nextInt();
            input.nextLine();

            String sql = "INSERT INTO peminjaman(id_buku,id_anggota,tanggal_pinjam,status) VALUES (?, ?, CURDATE(), 'Dipinjam')";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, idBuku);
            ps.setInt(2, idAnggota);

            ps.executeUpdate();

            System.out.println("\nBuku berhasil dipinjam.");

            ps.close();
            conn.close();

        } catch (SQLException e) {

            System.out.println("Gagal meminjam buku.");
            System.out.println(e.getMessage());

        }

    }

    // ==========================
    // Kembalikan Buku
    // ==========================
    public void kembalikanBuku() {

        try {

            Connection conn = DatabaseConnection.getConnection();

            System.out.println("\n=== KEMBALIKAN BUKU ===");

            System.out.print("ID Peminjaman : ");
            int idPinjam = input.nextInt();
            input.nextLine();

            String sql = "UPDATE peminjaman SET status='Kembali', tanggal_kembali=CURDATE() WHERE id_pinjam=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, idPinjam);

            int hasil = ps.executeUpdate();

            if (hasil > 0) {
                System.out.println("\nBuku berhasil dikembalikan.");
            } else {
                System.out.println("\nID peminjaman tidak ditemukan.");
            }

            ps.close();
            conn.close();

        } catch (SQLException e) {

            System.out.println("Gagal mengembalikan buku.");
            System.out.println(e.getMessage());

        }

    }

    // ==========================
    // Lihat Riwayat Peminjaman
    // ==========================
    public void lihatRiwayat() {

        try {

            Connection conn = DatabaseConnection.getConnection();

            String sql = "SELECT * FROM peminjaman";

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n==============================");
            System.out.println("RIWAYAT PEMINJAMAN");
            System.out.println("==============================");

            while (rs.next()) {

                System.out.println("--------------------------------");

                System.out.println("ID Pinjam       : " + rs.getInt("id_pinjam"));
                System.out.println("ID Buku         : " + rs.getInt("id_buku"));
                System.out.println("ID Anggota      : " + rs.getInt("id_anggota"));
                System.out.println("Tanggal Pinjam  : " + rs.getDate("tanggal_pinjam"));
                System.out.println("Tanggal Kembali : " + rs.getDate("tanggal_kembali"));
                System.out.println("Status          : " + rs.getString("status"));

            }

            rs.close();
            ps.close();
            conn.close();

        } catch (SQLException e) {

            System.out.println("Gagal menampilkan data.");
            System.out.println(e.getMessage());

        }

    }

}