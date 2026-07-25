package dao;

import model.Dokter;
import model.CrudOperasi;
import util.KoneksiDatabase;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class DokterDAO implements CrudOperasi {

    private Dokter dokter;

    public DokterDAO() {
    }

    public DokterDAO(Dokter dokter) {
        this.dokter = dokter;
    }

    // Ambil semua data dokter dari database, dikembalikan sebagai List
    public List<Dokter> getAllDokter() {
        List<Dokter> listDokter = new ArrayList<>();
        String sql = "SELECT * FROM dokter";

        try (Connection conn = KoneksiDatabase.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Dokter d = new Dokter();
                d.setId(rs.getInt("id"));
                d.setNama(rs.getString("nama"));
                d.setAlamat(""); // dokter tidak punya kolom alamat di tabel, boleh dikosongkan
                d.setNoHp(rs.getString("no_hp"));
                d.setSpesialisasi(rs.getString("spesialisasi"));
                listDokter.add(d);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal mengambil data dokter: " + e.getMessage());
        }

        return listDokter;
    }

    @Override
    public void tambah() {
        String sql = "INSERT INTO dokter (nama, spesialisasi, no_hp) VALUES (?, ?, ?)";

        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, dokter.getNama());
            pst.setString(2, dokter.getSpesialisasi());
            pst.setString(3, dokter.getNoHp());
            pst.executeUpdate();

            JOptionPane.showMessageDialog(null, "Data dokter berhasil ditambahkan.");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal menambah data: " + e.getMessage());
        }
    }

    @Override
    public void ubah(int id) {
        String sql = "UPDATE dokter SET nama=?, spesialisasi=?, no_hp=? WHERE id=?";

        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, dokter.getNama());
            pst.setString(2, dokter.getSpesialisasi());
            pst.setString(3, dokter.getNoHp());
            pst.setInt(4, id);
            pst.executeUpdate();

            JOptionPane.showMessageDialog(null, "Data dokter berhasil diubah.");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal mengubah data: " + e.getMessage());
        }
    }

    @Override
    public void hapus(int id) {
        String sql = "DELETE FROM dokter WHERE id=?";

        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, id);
            pst.executeUpdate();

            JOptionPane.showMessageDialog(null, "Data dokter berhasil dihapus.");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal menghapus data: " + e.getMessage());
        }
    }

    @Override
    public List<Dokter> cari(String keyword) {
        List<Dokter> hasil = new ArrayList<>();
        String sql = "SELECT * FROM dokter WHERE nama LIKE ?";

        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, "%" + keyword + "%");
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                Dokter d = new Dokter();
                d.setId(rs.getInt("id"));
                d.setNama(rs.getString("nama"));
                d.setNoHp(rs.getString("no_hp"));
                d.setSpesialisasi(rs.getString("spesialisasi"));
                hasil.add(d);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal mencari data: " + e.getMessage());
        }

        return hasil;
    }
}