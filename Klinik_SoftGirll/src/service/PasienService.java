package service;

import model.Pasien;

import java.util.ArrayList;
import java.util.List;

public class PasienService implements DataService<Pasien>{

    private static ArrayList<Pasien> dataPasien = new ArrayList<>();

    @Override
    public void tambah(Pasien p) {
        dataPasien.add(p);
    }

    @Override
    public List<Pasien> getAll() {
        return dataPasien;
    }

    @Override
    public void hapus(Pasien p) {
        dataPasien.remove(p);
    }
}
