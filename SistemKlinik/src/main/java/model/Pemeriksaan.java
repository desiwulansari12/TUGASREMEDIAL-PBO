package model;

import java.time.LocalDate;

public class Pemeriksaan {
    private int id;
    private Pasien pasien;
    private Dokter dokter;
    private LocalDate tanggal;
    private String diagnosa;
    private String resepObat;

    public Pemeriksaan() {
    }

    public Pemeriksaan(int id, Pasien pasien, Dokter dokter, LocalDate tanggal, String diagnosa, String resepObat) {
        this.id = id;
        this.pasien = pasien;
        this.dokter = dokter;
        this.tanggal = tanggal;
        this.diagnosa = diagnosa;
        this.resepObat = resepObat;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Pasien getPasien() {
        return pasien;
    }

    public void setPasien(Pasien pasien) {
        this.pasien = pasien;
    }

    public Dokter getDokter() {
        return dokter;
    }

    public void setDokter(Dokter dokter) {
        this.dokter = dokter;
    }

    public LocalDate getTanggal() {
        return tanggal;
    }

    public void setTanggal(LocalDate tanggal) {
        this.tanggal = tanggal;
    }

    public String getDiagnosa() {
        return diagnosa;
    }

    public void setDiagnosa(String diagnosa) {
        this.diagnosa = diagnosa;
    }

    public String getResepObat() {
        return resepObat;
    }

    public void setResepObat(String resepObat) {
        this.resepObat = resepObat;
    }
}