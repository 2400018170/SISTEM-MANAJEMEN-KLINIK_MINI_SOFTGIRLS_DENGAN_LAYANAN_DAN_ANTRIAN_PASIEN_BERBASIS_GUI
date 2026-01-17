package gui;

import model.Pasien;
import service.PasienService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class DataPasienGUI extends JFrame {

    JTextField txtId, txtNama, txtUmur, txtAlamat;
    private PasienService service = new PasienService();
    private DefaultTableModel model;

    public DataPasienGUI(){
        setTitle("Data Pasien");
        setSize(400,300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        txtId = new JTextField();
        txtNama = new JTextField();
        txtUmur = new JTextField();
        txtAlamat = new JTextField();
    }
    private void tambah(){
        Pasien p = new Pasien(
                txtId.getText(),
                txtNama.getText(),
                Integer.parseInt(txtUmur.getText()),
                txtAlamat.getText()
        );

        service.tambah(p);

        model.addRow(new Object[]{
                p.getNama(),
                p.getUmur(),
                p.getAlamat()
        });

    }
}
