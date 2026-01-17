package gui;

import model.User;
import model.Antrian;
import service.AntrianService;

import javax.swing.*;

public class DokterGUI extends JFrame {

    User user;
    String jenisDokter;
    private Antrian antrianAktif;

    AntrianService antrianService = AntrianService.getInstance();

    public DokterGUI(User user, String jenisDokter) {
        this.user = user;
        this.jenisDokter = jenisDokter;

        setTitle("Dashboard Dokter - " + jenisDokter);
        setSize(400,350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));

        JLabel lbl = new JLabel(
                "Selamat Datang Dokter (" + jenisDokter + ")",
                SwingConstants.CENTER
        );
        lbl.setAlignmentX(CENTER_ALIGNMENT);

        JButton btnList = new JButton("Lihat Daftar Antrian");
        JButton btnPanggil = new JButton("Panggil Pasien Berikutnya");
        JButton btnRekam = new JButton("Input Rekam Medis");
        JButton btnHistory = new JButton("Riwayat Rekam Medis");
        JButton btnLogout = new JButton("Logout");

        add(lbl);
        add(btnList);
        add(btnPanggil);
        add(btnRekam);
        add(btnHistory);
        add(btnLogout);

        btnList.addActionListener(e -> lihatAntrian());
        btnPanggil.addActionListener(e -> panggilPasien());
        btnRekam.addActionListener(e -> inputRekamMedis());
        btnHistory.addActionListener(e -> lihatHistory());
        btnLogout.addActionListener(e -> logout());
    }

    // ================= MENU =================

    private void lihatAntrian() {
        StringBuilder sb = new StringBuilder("Antrian " + jenisDokter + ":\n\n");
        int no = 1;

        for (Antrian a : antrianService.getAll()) {
            if (a.getJenisDokter().equals(jenisDokter)) {
                sb.append(no++)
                        .append(". ")
                        .append(a.getPasien().getNama())
                        .append(" (No ").append(a.getNomor()).append(")\n");
            }
        }

        if (no == 1)
            sb.append("Belum ada antrian");

        JOptionPane.showMessageDialog(this, sb.toString());
    }

    private void panggilPasien() {
        for (Antrian a : antrianService.getAll()) {
            if (a.getJenisDokter().equals(jenisDokter)) {

                antrianAktif = a; // SIMPAN ANTRIAN AKTIF

                JOptionPane.showMessageDialog(this,
                        "Memanggil pasien:\n" +
                                a.getPasien().getNama() +
                                "\nNomor: " + a.getNomor());

                antrianService.getAll().remove(a);
                return;
            }
        }
        JOptionPane.showMessageDialog(this,"Tidak ada antrian");
    }


    private void inputRekamMedis() {
        if (antrianAktif == null){
            JOptionPane.showMessageDialog(this,
                    "Panggil pasien terlebih dahulu!");
            return;
        }

        new RekamMedisGUI(antrianAktif).setVisible(true);
    }

    private void lihatHistory() {
        new HistoryRekamMedisGUI(jenisDokter).setVisible(true);
    }

    private void logout() {
        dispose();
        new LoginGUI().setVisible(true);
    }

}
