package gui;

import model.Antrian;
import service.AntrianService;

import javax.swing.*;

public class AntrianAdminGUI extends JFrame {
    AntrianService service = AntrianService.getInstance();
    JTextArea area;

    public AntrianAdminGUI(){
        setTitle("Antrian Pasien");
        setSize(400,300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        area = new JTextArea();
        JButton btnPanggil = new JButton("Panggil Berikutnya");

        btnPanggil.addActionListener(e->{
            Antrian a = service.panggilBerikutnya();
            if (a==null){
                area.setText("Tidak ada antrian");
            }else {
                area.setText("Memanggil : "+ a.getNomor() + " - " + a.getPasien().getNama());

                new RekamMedisGUI(a).setVisible(true);
            }
        });


        add(new JScrollPane(area));
        add(btnPanggil, "South");
    }
}
