package service;

public class LaporanKlinikService implements LaporanService {

    private PasienService pasienService = new PasienService();

    @Override
    public String generate() {

        int totalPasien = pasienService.getAll().size();
        int totalAntrian =AntrianService.getInstance().getAll().size();

        return "LAPORAN KLINIK\n\n" +
                "Total Pasien Terdaftar : " + totalPasien + "\n" +
                "Total Antrian         : " + totalAntrian;
    }
}
