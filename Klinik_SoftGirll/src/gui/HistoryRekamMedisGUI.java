package gui;

import model.RekamMedis;
import service.RekamMedisService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class HistoryRekamMedisGUI extends JFrame {

    JTable table;
    DefaultTableModel model;
    RekamMedisService service = RekamMedisService.getInstance();

    public HistoryRekamMedisGUI(String jenisDokter) {
        setTitle("Riwayat Rekam Medis - " + jenisDokter);
        setSize(600, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Kolom tabel
        String[] kolom = {"Pasien", "Keluhan", "Diagnosa", "Tindakan", "Tanggal"};
        model = new DefaultTableModel(kolom, 0);

        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Load data rekam medis sesuai dokter
        loadData(jenisDokter);
    }

    private void loadData(String jenisDokter) {
        // Kosongkan dulu tabel
        model.setRowCount(0);

        for (RekamMedis rm : service.getAll()) {
            if (rm.getDokter().equals(jenisDokter)) { // filter per dokter
                model.addRow(new Object[]{
                        rm.getPasien().getNama(),
                        rm.getKeluhan(),
                        rm.getDiagnosa(),
                        rm.getTindakan(),
                        rm.getTanggal()
                });
            }
        }

        if (model.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this,
                    "Belum ada rekam medis untuk dokter " + jenisDokter,
                    "Info",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
