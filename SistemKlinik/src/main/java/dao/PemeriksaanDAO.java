package dao;

import model.Pemeriksaan;
import model.Pasien;
import model.Dokter;
import model.CrudOperasi;
import util.KoneksiDatabase;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class PemeriksaanDAO implements CrudOperasi<Pemeriksaan> {

    private Pemeriksaan pemeriksaan;

    public PemeriksaanDAO() {
    }

    public PemeriksaanDAO(Pemeriksaan pemeriksaan) {
        this.pemeriksaan = pemeriksaan;
    }

    // Query JOIN supaya langsung dapat nama pasien & dokter, bukan cuma ID
    public List<Pemeriksaan> getAllPemeriksaan() {
        List<Pemeriksaan> list = new ArrayList<>();
        String sql = "SELECT p.id, p.tanggal, p.diagnosa, p.resep_obat, " +
                     "pa.id as pasien_id, pa.nama as pasien_nama, " +
                     "dk.id as dokter_id, dk.nama as dokter_nama, dk.spesialisasi " +
                     "FROM pemeriksaan p " +
                     "JOIN pasien pa ON p.id_pasien = pa.id " +
                     "JOIN dokter dk ON p.id_dokter = dk.id";

        try (Connection conn = KoneksiDatabase.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Pasien pasien = new Pasien();
                pasien.setId(rs.getInt("pasien_id"));
                pasien.setNama(rs.getString("pasien_nama"));

                Dokter dokter = new Dokter();
                dokter.setId(rs.getInt("dokter_id"));
                dokter.setNama(rs.getString("dokter_nama"));
                dokter.setSpesialisasi(rs.getString("spesialisasi"));

                Pemeriksaan pm = new Pemeriksaan();
                pm.setId(rs.getInt("id"));
                pm.setPasien(pasien);
                pm.setDokter(dokter);
                pm.setTanggal(rs.getDate("tanggal").toLocalDate());
                pm.setDiagnosa(rs.getString("diagnosa"));
                pm.setResepObat(rs.getString("resep_obat"));

                list.add(pm);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal mengambil data pemeriksaan: " + e.getMessage());
        }

        return list;
    }

    @Override
    public void tambah() {
        String sql = "INSERT INTO pemeriksaan (id_pasien, id_dokter, tanggal, diagnosa, resep_obat) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, pemeriksaan.getPasien().getId());
            pst.setInt(2, pemeriksaan.getDokter().getId());
            pst.setDate(3, Date.valueOf(pemeriksaan.getTanggal()));
            pst.setString(4, pemeriksaan.getDiagnosa());
            pst.setString(5, pemeriksaan.getResepObat());
            pst.executeUpdate();

            JOptionPane.showMessageDialog(null, "Data pemeriksaan berhasil ditambahkan.");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal menambah data: " + e.getMessage());
        }
    }

    @Override
    public void ubah(int id) {
        String sql = "UPDATE pemeriksaan SET id_pasien=?, id_dokter=?, tanggal=?, diagnosa=?, resep_obat=? WHERE id=?";

        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, pemeriksaan.getPasien().getId());
            pst.setInt(2, pemeriksaan.getDokter().getId());
            pst.setDate(3, Date.valueOf(pemeriksaan.getTanggal()));
            pst.setString(4, pemeriksaan.getDiagnosa());
            pst.setString(5, pemeriksaan.getResepObat());
            pst.setInt(6, id);
            pst.executeUpdate();

            JOptionPane.showMessageDialog(null, "Data pemeriksaan berhasil diubah.");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal mengubah data: " + e.getMessage());
        }
    }

    @Override
    public void hapus(int id) {
        String sql = "DELETE FROM pemeriksaan WHERE id=?";

        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, id);
            pst.executeUpdate();

            JOptionPane.showMessageDialog(null, "Data pemeriksaan berhasil dihapus.");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal menghapus data: " + e.getMessage());
        }
    }

    @Override
    public List<Pemeriksaan> cari(String keyword) {
        List<Pemeriksaan> hasil = new ArrayList<>();
        String sql = "SELECT p.id, p.tanggal, p.diagnosa, p.resep_obat, " +
                     "pa.id as pasien_id, pa.nama as pasien_nama, " +
                     "dk.id as dokter_id, dk.nama as dokter_nama, dk.spesialisasi " +
                     "FROM pemeriksaan p " +
                     "JOIN pasien pa ON p.id_pasien = pa.id " +
                     "JOIN dokter dk ON p.id_dokter = dk.id " +
                     "WHERE pa.nama LIKE ?";

        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, "%" + keyword + "%");
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                Pasien pasien = new Pasien();
                pasien.setId(rs.getInt("pasien_id"));
                pasien.setNama(rs.getString("pasien_nama"));

                Dokter dokter = new Dokter();
                dokter.setId(rs.getInt("dokter_id"));
                dokter.setNama(rs.getString("dokter_nama"));
                dokter.setSpesialisasi(rs.getString("spesialisasi"));

                Pemeriksaan pm = new Pemeriksaan();
                pm.setId(rs.getInt("id"));
                pm.setPasien(pasien);
                pm.setDokter(dokter);
                pm.setTanggal(rs.getDate("tanggal").toLocalDate());
                pm.setDiagnosa(rs.getString("diagnosa"));
                pm.setResepObat(rs.getString("resep_obat"));

                hasil.add(pm);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal mencari data: " + e.getMessage());
        }

        return hasil;
    }
}