package model;

import java.time.LocalDate;

public class Pasien extends Person {
    private LocalDate tglLahir;

    public Pasien() {
        super();
    }

    public Pasien(int id, String nama, String alamat, String noHp, LocalDate tglLahir) {
        super(id, nama, alamat, noHp);
        this.tglLahir = tglLahir;
    }

    public LocalDate getTglLahir() {
        return tglLahir;
    }

    public void setTglLahir(LocalDate tglLahir) {
        this.tglLahir = tglLahir;
    }

    @Override
    public String getInfo() {
        return "Pasien: " + getNama() + " (Lahir: " + tglLahir + ")";
    }
}