package dao;

import model.Pasien;
import model.CrudOperasi;
import util.KoneksiDatabase;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class PasienDAO implements CrudOperasi<Pasien> {

    private Pasien pasien;

    public PasienDAO() {
    }

    public PasienDAO(Pasien pasien) {
        this.pasien = pasien;
    }

    public List<Pasien> getAllPasien() {
        List<Pasien> listPasien = new ArrayList<>();
        String sql = "SELECT * FROM pasien";

        try (Connection conn = KoneksiDatabase.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Pasien p = new Pasien();
                p.setId(rs.getInt("id"));
                p.setNama(rs.getString("nama"));
                p.setAlamat(rs.getString("alamat"));
                p.setNoHp(rs.getString("no_hp"));
                Date tgl = rs.getDate("tgl_lahir");
                if (tgl != null) {
                    p.setTglLahir(tgl.toLocalDate());
                }
                listPasien.add(p);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal mengambil data pasien: " + e.getMessage());
        }

        return listPasien;
    }

    @Override
    public void tambah() {
        String sql = "INSERT INTO pasien (nama, alamat, no_hp, tgl_lahir) VALUES (?, ?, ?, ?)";

        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, pasien.getNama());
            pst.setString(2, pasien.getAlamat());
            pst.setString(3, pasien.getNoHp());
            pst.setDate(4, Date.valueOf(pasien.getTglLahir()));
            pst.executeUpdate();

            JOptionPane.showMessageDialog(null, "Data pasien berhasil ditambahkan.");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal menambah data: " + e.getMessage());
        }
    }

    @Override
    public void ubah(int id) {
        String sql = "UPDATE pasien SET nama=?, alamat=?, no_hp=?, tgl_lahir=? WHERE id=?";

        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, pasien.getNama());
            pst.setString(2, pasien.getAlamat());
            pst.setString(3, pasien.getNoHp());
            pst.setDate(4, Date.valueOf(pasien.getTglLahir()));
            pst.setInt(5, id);
            pst.executeUpdate();

            JOptionPane.showMessageDialog(null, "Data pasien berhasil diubah.");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal mengubah data: " + e.getMessage());
        }
    }

    @Override
    public void hapus(int id) {
        String sql = "DELETE FROM pasien WHERE id=?";

        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, id);
            pst.executeUpdate();

            JOptionPane.showMessageDialog(null, "Data pasien berhasil dihapus.");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal menghapus data: " + e.getMessage());
        }
    }

    @Override
    public List<Pasien> cari(String keyword) {
        List<Pasien> hasil = new ArrayList<>();
        String sql = "SELECT * FROM pasien WHERE nama LIKE ?";

        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, "%" + keyword + "%");
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                Pasien p = new Pasien();
                p.setId(rs.getInt("id"));
                p.setNama(rs.getString("nama"));
                p.setAlamat(rs.getString("alamat"));
                p.setNoHp(rs.getString("no_hp"));
                Date tgl = rs.getDate("tgl_lahir");
                if (tgl != null) {
                    p.setTglLahir(tgl.toLocalDate());
                }
                hasil.add(p);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal mencari data: " + e.getMessage());
        }

        return hasil;
    }
}