package model;

public class RekamMedis {
    private Pasien pasien;
    private String keluhan;
    private String diagnosa;
    private String tindakan;
    private String tanggal;
    private String dokter;

    public RekamMedis(Pasien pasien, String keluhan, String diagnosa, String tindakan, String tanggal, String dokter) {
        this.pasien = pasien;
        this.keluhan = keluhan;
        this.diagnosa = diagnosa;
        this.tindakan = tindakan;
        this.tanggal = tanggal;
        this.dokter = dokter;
    }

    public Pasien getPasien(){
        return pasien;
    }
    public String getKeluhan(){
        return keluhan;
    }
    public String getDiagnosa(){
        return diagnosa;
    }
    public String getTindakan(){
        return tindakan;
    }
    public String getTanggal() {
        return tanggal;
    }
    public String getDokter(){
        return dokter;
    }
}
