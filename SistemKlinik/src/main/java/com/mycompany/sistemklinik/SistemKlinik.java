package com.mycompany.sistemklinik;

import java.sql.Connection;
import util.KoneksiDatabase;

public class SistemKlinik {
    public static void main(String[] args) {
        Connection conn = KoneksiDatabase.getConnection();
        if (conn != null) {
            System.out.println("Koneksi ke database BERHASIL!");
        } else {
            System.out.println("Koneksi ke database GAGAL.");
        }
    }
}