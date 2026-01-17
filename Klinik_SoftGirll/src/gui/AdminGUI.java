package gui;

import service.*;
import javax.swing.*;
import java.awt.*;
import model.User;

public class AdminGUI extends JFrame {

    private PasienService pasienService = new PasienService();
    private AntrianService antrianService = AntrianService.getInstance();
    private LaporanService laporanKlinik = new LaporanKlinikService();
    private LaporanService laporanBPJS = new BPJSService();
    User user;
    public AdminGUI(User user) {

        setTitle("Dashboard Admin Klinik");
        setSize(450,400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(6,1,10,10));

        JButton btnPasien   = new JButton("Data Pasien");
        JButton btnAntrian  = new JButton("Data Antrian");
        JButton btnLaporan  = new JButton("Laporan Klinik");
        JButton btnBPJS     = new JButton("Laporan BPJS");
        JButton btnLogout   = new JButton("Logout");

        add(btnPasien);
        add(btnAntrian);
        add(btnLaporan);
        add(btnBPJS);
        add(btnLogout);

        btnPasien.addActionListener(e -> tampilPasien());
        btnAntrian.addActionListener(e -> tampilAntrian());
        btnLaporan.addActionListener(e -> tampilLaporanKlinik());
        btnBPJS.addActionListener(e -> tampilBPJS());
        btnLogout.addActionListener(e -> logout());
    }

    // ================= MENU ACTION =================

    private void tampilPasien() {
        StringBuilder sb = new StringBuilder("DATA PASIEN\n\n");

        if (pasienService.getAll().isEmpty()) {
            sb.append("Belum ada pasien");
        } else {
            pasienService.getAll().forEach(p ->
                    sb.append("- ").append(p.getNama()).append("\n")
            );
        }

        JOptionPane.showMessageDialog(this, sb.toString());
    }

    private void tampilAntrian() {
        StringBuilder sb = new StringBuilder("DATA ANTRIAN\n\n");

        if (antrianService.getAll().isEmpty()) {
            sb.append("Tidak ada antrian");
        } else {
            antrianService.getAll().forEach(a ->
                    sb.append(a.getPasien().getNama())
                            .append(" | ")
                            .append(a.getJenisDokter())
                            .append(" | No ")
                            .append(a.getNomor())
                            .append("\n")
            );
        }

        JOptionPane.showMessageDialog(this, sb.toString());
    }

    private void tampilLaporanKlinik() {
        JOptionPane.showMessageDialog(this,
                laporanKlinik.generate()
        );
    }

    private void tampilBPJS() {
        JOptionPane.showMessageDialog(this,
                laporanBPJS.generate()
        );
    }

    private void logout() {
        dispose();
        new LoginGUI().setVisible(true);
    }
}
