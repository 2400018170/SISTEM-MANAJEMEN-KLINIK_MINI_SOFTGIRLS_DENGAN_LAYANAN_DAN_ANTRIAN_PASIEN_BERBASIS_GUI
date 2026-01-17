package gui;

import model.Antrian;
import model.RekamMedis;
import service.RekamMedisService;

import javax.swing.*;
import java.awt.*;

public class RekamMedisGUI extends JFrame {
    JTextField txtKeluhan, txtDiagnosa, txtTindakan;
    RekamMedisService service = RekamMedisService.getInstance();
    Antrian antrian;

    public  RekamMedisGUI(Antrian antrian) {
        this.antrian = antrian;

        setTitle("Rekam Medis Pasien");
        setSize(400,300);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5,2));

        add(new JLabel("Keluhan"));
        txtKeluhan = new JTextField();
        add(txtKeluhan);

        add(new JLabel("Diagnosa"));
        txtDiagnosa = new JTextField();
        add(txtDiagnosa);

        add(new JLabel("Tindakan"));
        txtTindakan = new JTextField();
        add(txtTindakan);

        JButton btnSimpan = new JButton("Simpan");
        btnSimpan.addActionListener(e -> simpan());
        add(btnSimpan);
    }

    private void simpan(){
        if(antrian == null || antrian.getPasien() == null){
            JOptionPane.showMessageDialog(this, "Pasien tidak ditemukan!");
            return;
        }

        RekamMedis rm = new RekamMedis(
                antrian.getPasien(),
                txtKeluhan.getText(),
                txtDiagnosa.getText(),
                txtTindakan.getText(),
                java.time.LocalDate.now().toString(),
                antrian.getJenisDokter()
        );

        RekamMedisService.getInstance().simpan(rm);

        JOptionPane.showMessageDialog(this, "Rekam medis berhasil disimpan");
        dispose();
    }

}
