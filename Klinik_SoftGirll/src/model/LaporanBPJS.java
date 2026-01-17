package model;

public class LaporanBPJS {

    private String bulan;
    private int totalPasien;
    private int totalKunjungan;

    public LaporanBPJS(String bulan, int totalPasien, int totalKunjungan) {
        this.bulan = bulan;
        this.totalPasien = totalPasien;
        this.totalKunjungan = totalKunjungan;
    }

    public String getBulan() {
        return bulan;
    }

    public int getTotalPasien() {
        return totalPasien;
    }

    public int getTotalKunjungan() {
        return totalKunjungan;
    }
}
