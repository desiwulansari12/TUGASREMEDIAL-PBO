package model;

public class Dokter extends Person {
    private String spesialisasi;

    public Dokter() {
        super();
    }

    public Dokter(int id, String nama, String alamat, String noHp, String spesialisasi) {
        super(id, nama, alamat, noHp);
        this.spesialisasi = spesialisasi;
    }

    public String getSpesialisasi() {
        return spesialisasi;
    }

    public void setSpesialisasi(String spesialisasi) {
        this.spesialisasi = spesialisasi;
    }

    @Override
    public String getInfo() {
        return "Dokter: " + getNama() + " (Spesialis " + spesialisasi + ")";
    }
}