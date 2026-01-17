package model;

public class Antrian {
    private int nomor;
    private Pasien pasien;
    private String jenisDokter;

    public Antrian(int nomor, Pasien pasien, String jenisDokter) {
        this.nomor = nomor;
        this.pasien = pasien;
        this.jenisDokter = jenisDokter;
    }

    public int getNomor() {
        return nomor;
    }
    public Pasien getPasien() {
        return pasien;
    }
    public String getJenisDokter() {
        return jenisDokter;
    }
}
