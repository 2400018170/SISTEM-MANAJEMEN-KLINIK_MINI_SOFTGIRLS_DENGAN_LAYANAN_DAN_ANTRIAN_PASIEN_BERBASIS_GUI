package gui;

import model.Pasien;
import model.Antrian;
import service.AntrianService;
import javax.swing.*;

public class AmbilAntrianGUI extends JFrame {

    AntrianService service = AntrianService.getInstance();
    Pasien pasien;
    String jenisDokter;

    public AmbilAntrianGUI(Pasien pasien,  String jenisDokter) {
        this.pasien = pasien;
        this.jenisDokter = jenisDokter;

        setTitle("Ambil Antrian");
        setSize(300,200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JButton btnAmbil = new JButton("Ambil Antrian");
        btnAmbil.addActionListener(e -> {
            Antrian a = service.ambilAntrian(pasien, jenisDokter);
            JOptionPane.showMessageDialog(this,
                    "Antrian berhasil diambil\nNomor antrian: " + a.getNomor() + "\nDokter : " + jenisDokter);
        });

        add(btnAmbil);
    }
}
