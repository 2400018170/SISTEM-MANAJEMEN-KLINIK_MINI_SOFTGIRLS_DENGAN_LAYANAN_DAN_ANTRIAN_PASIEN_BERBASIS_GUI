package gui;

import service.BPJSService;
import service.RekamMedisService;
import model.LaporanBPJS;

import javax.swing.*;

public class LaporanBPJSGUI extends JFrame {

    JTextField txtBulan;
    JTextArea area;
    BPJSService service = new BPJSService();
    RekamMedisService rmService = RekamMedisService.getInstance();

    public LaporanBPJSGUI() {
        setTitle("Laporan BPJS Bulanan");
        setSize(400,300);
        setLocationRelativeTo(null);

        txtBulan = new JTextField("2026-01");
        area = new JTextArea();

        JButton btn = new JButton("Generate");

        btn.addActionListener(e -> {
            LaporanBPJS l = service.generateLaporan(
                    txtBulan.getText(),
                    rmService.getAll()
            );

            area.setText(
                    "Bulan : " + l.getBulan() + "\n" +
                            "Total Pasien : " + l.getTotalPasien() + "\n" +
                            "Total Kunjungan : " + l.getTotalKunjungan()
            );
        });

        add(txtBulan, "North");
        add(new JScrollPane(area));
        add(btn, "South");
    }
}
