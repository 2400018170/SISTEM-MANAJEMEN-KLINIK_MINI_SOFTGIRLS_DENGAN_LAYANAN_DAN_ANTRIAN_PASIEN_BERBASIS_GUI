package gui;

import model.Pasien;
import model.User;
import model.Antrian;
import service.AntrianService;
import service.PasienService;

import javax.swing.*;
import java.util.List;

public class PasienGUI extends JFrame {

    User user;
    Pasien pasien;
    String jenisDokter = null;

    PasienService pasienService = new PasienService();
    AntrianService service = AntrianService.getInstance();

    public PasienGUI(User user){
        this.user = user;

        // Pasien dibuat kosong dulu
        this.pasien = new Pasien();
        this.pasien.setId(user.getUsername()); // relasi ke user

        setTitle("Dashboard Pasien - " + user.getUsername());
        setSize(400,300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));

        JButton btnInput = new JButton("Input Data Diri");
        JButton btnDaftar = new JButton("Daftar Berobat");
        JButton btnAmbil = new JButton("Ambil Nomor Antrian");
        JButton btnStatus = new JButton("Status Antrian");
        JButton btnLogout = new JButton("Logout");

        add(btnInput);
        add(btnDaftar);
        add(btnAmbil);
        add(btnStatus);
        add(btnLogout);

        btnInput.addActionListener(e -> inputDataDiri());
        btnDaftar.addActionListener(e -> daftarBerobat());
        btnAmbil.addActionListener(e -> ambilAntrian());
        btnStatus.addActionListener(e -> statusAntrian());
        btnLogout.addActionListener(e -> logout());
    }

    // ================= MENU =================

    private void inputDataDiri(){
        String nama = JOptionPane.showInputDialog(this, "Nama:");
        String alamat = JOptionPane.showInputDialog(this, "Alamat:");

        int umur = 0;
        boolean valid = false;
        while(!valid){
            try {
                String inputUmur = JOptionPane.showInputDialog(this, "Umur:");
                umur = Integer.parseInt(inputUmur);
                valid = true;
            } catch (NumberFormatException e){
                JOptionPane.showMessageDialog(this,"Umur harus berupa angka!");
            }
        }

        pasien.setNama(nama);
        pasien.setAlamat(alamat);
        pasien.setUmur(umur);

        pasienService.tambah(pasien);

        JOptionPane.showMessageDialog(this,"Data diri berhasil disimpan");


    }

    private void daftarBerobat(){
        String[] pilihan = {
                "Dokter Umum",
                "Dokter Anak",
                "Dokter Gigi"
        };

        jenisDokter = (String) JOptionPane.showInputDialog(
                this,
                "Pilih jenis dokter:",
                "Daftar Berobat",
                JOptionPane.QUESTION_MESSAGE,
                null,
                pilihan,
                pilihan[0]
        );

        if (jenisDokter != null) {
            JOptionPane.showMessageDialog(this,
                    "Anda memilih: " + jenisDokter +
                            "\nSilakan ambil nomor antrian");
        }
    }

    private void ambilAntrian(){
        if (jenisDokter == null){
            JOptionPane.showMessageDialog(this,
                    "Silakan daftar berobat terlebih dahulu!");
            return;
        }

        Antrian a = service.ambilAntrian(pasien, jenisDokter);
        JOptionPane.showMessageDialog(this,
                "Nomor Antrian: " + a.getNomor() +
                        "\nDokter: " + jenisDokter);
    }

    private void statusAntrian(){
        StringBuilder sb = new StringBuilder();
        int posisiGlobal;

        boolean adaAntrian = false;

        // Loop semua dokter di antrian
        for (String dokter : new String[]{"Dokter Umum", "Dokter Anak", "Dokter Gigi"}) {
            List<Antrian> listAntrian = service.getByDokter(dokter);
            posisiGlobal = 1;

            for (Antrian a : listAntrian){
                if(a.getPasien().getId().equals(pasien.getId())){
                    sb.append("Dokter: ").append(a.getJenisDokter())
                            .append("\nNomor Antrian: ").append(a.getNomor())
                            .append("\nPosisi: ").append(posisiGlobal)
                            .append("\n\n");
                    adaAntrian = true;
                }
                posisiGlobal++;
            }
        }

        if(!adaAntrian){
            sb.append("Anda belum mengambil antrian");
        }

        JOptionPane.showMessageDialog(this, sb.toString());
    }


    private void logout(){
        dispose();
        new LoginGUI().setVisible(true);
    }
}
