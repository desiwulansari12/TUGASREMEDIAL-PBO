package model;

import java.util.List;

public interface CrudOperasi<T> {
    void tambah();
    void ubah(int id);
    void hapus(int id);
    List<T> cari(String keyword);
}