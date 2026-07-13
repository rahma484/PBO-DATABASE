package service;

import database.DatabaseConnection;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class BookService {

    Scanner input = new Scanner(System.in);

    // ==========================
    // Tambah Buku
    // ==========================
    public void tambahBuku() {

        try {

            Connection conn = DatabaseConnection.getConnection();

            System.out.println("\n=== TAMBAH BUKU ===");

            System.out.print("Judul Buku    : ");
            String judul = input.nextLine();

            System.out.print("Penulis       : ");
            String penulis = input.nextLine();

            System.out.print("Stok          : ");
            int stok = input.nextInt();
            input.nextLine();

            CallableStatement cs =
                    conn.prepareCall("{CALL TambahBuku(?,?,?)}");

            cs.setString(1, judul);
            cs.setString(2, penulis);
            cs.setInt(3, stok);

            cs.execute();

            System.out.println("\nData buku berhasil ditambahkan.");

            cs.close();
            conn.close();

        } catch (SQLException e) {

            System.out.println("Gagal menambah buku.");
            System.out.println(e.getMessage());

        }

    }

    // ==========================
    // Lihat Semua Buku
    // ==========================
    public void lihatBuku() {

        try {

            Connection conn = DatabaseConnection.getConnection();

            String sql = "SELECT * FROM buku";

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n===============================");
            System.out.println("        DAFTAR BUKU");
            System.out.println("===============================");

            System.out.printf("%-5s %-25s %-20s %-5s\n",
                    "ID",
                    "Judul",
                    "Penulis",
                    "Stok");

            System.out.println("--------------------------------------------------------------");

            while (rs.next()) {

                System.out.printf("%-5d %-25s %-20s %-5d\n",

                        rs.getInt("id_buku"),

                        rs.getString("judul"),

                        rs.getString("penulis"),

                        rs.getInt("stok"));

            }

            rs.close();
            ps.close();
            conn.close();

        } catch (SQLException e) {

            System.out.println("Gagal mengambil data buku.");
            System.out.println(e.getMessage());

        }

    }

}