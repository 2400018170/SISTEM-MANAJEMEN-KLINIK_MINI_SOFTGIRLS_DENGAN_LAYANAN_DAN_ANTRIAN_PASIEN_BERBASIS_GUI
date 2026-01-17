package service;

import model.Antrian;
import model.Pasien;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Map;
import java.util.HashMap;

public class AntrianService {

    private static AntrianService instance;   // Singleton
    private Queue<Antrian> antrian = new LinkedList<>();
    private Map<String, Integer> nomorPerDokter = new HashMap<>();

    private AntrianService(){}

    public static AntrianService getInstance(){
        if(instance == null)
            instance = new AntrianService();
        return instance;
    }

    // ================= METHOD UTAMA =================
    public Antrian ambilAntrian(Pasien pasien, String jenisDokter){
        int nomorTerakhir = nomorPerDokter.getOrDefault(jenisDokter, 0);
        int nomorBaru = nomorTerakhir + 1;
        nomorPerDokter.put(jenisDokter, nomorBaru);
        Antrian a = new Antrian(nomorBaru, pasien, jenisDokter);
        antrian.add(a);

        return a;
    }

    // Panggil pasien berikutnya
    public Antrian panggilBerikutnya(){
        return antrian.poll();
    }

    // Lihat semua antrian
    public Queue<Antrian> getAll(){
        return antrian;
    }

    // Lihat antrian per dokter
    public List<Antrian> getByDokter(String jenisDokter){
        List<Antrian> hasil = new ArrayList<>();
        for (Antrian a : antrian) {
            if (a.getJenisDokter().equals(jenisDokter)) {
                hasil.add(a);
            }
        }
        return hasil;
    }
}
