package service;

import model.RekamMedis;
import model.LaporanBPJS;
import java.util.List;

public class BPJSService implements LaporanService {

    private RekamMedisService rekamMedisService = RekamMedisService.getInstance(); // ✅

    @Override
    public String generate() {
        String bulan = java.time.LocalDate.now().toString().substring(0,7);

        LaporanBPJS laporan = generateLaporan(
                bulan,
                rekamMedisService.getAll()
        );

        return "LAPORAN BPJS\n\n" +
                "Bulan           : " + laporan.getBulan() + "\n" +
                "Total Pasien    : " + laporan.getTotalPasien() + "\n" +
                "Total Kunjungan : " + laporan.getTotalKunjungan();
    }

    public LaporanBPJS generateLaporan(String bulan, List<RekamMedis> data) {
        int totalPasien = 0;

        for (RekamMedis r : data) {
            if (r.getTanggal().startsWith(bulan)) {
                totalPasien++;
            }
        }

        int totalKunjungan = totalPasien; // asumsi sederhana
        return new LaporanBPJS(bulan, totalPasien, totalKunjungan);
    }
}
