package model;

public class Pasien extends Orang{
    private String id;
    private int umur;
    private String alamat;

    public Pasien() {
        super("");
    }

    public Pasien(String nama, String id, int umur, String alamat) {
        super(nama);
        this.id = id;
        this.umur = umur;
        this.alamat = alamat;
    }

    public String getId(){
        return id;
    }

    public int getUmur(){
        return umur;
    }

    public String getAlamat(){
        return alamat;
    }

    public void setId(String id){
        this.id = id;
    }
    public void setUmur(int umur){
        this.umur = umur;
    }
    public void setAlamat(String alamat){
        this.alamat = alamat;
    }
}
