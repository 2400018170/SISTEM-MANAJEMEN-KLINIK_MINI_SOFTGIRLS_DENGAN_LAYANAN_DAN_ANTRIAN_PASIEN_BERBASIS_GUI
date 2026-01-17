package gui;

import model.User;
import service.LoginService;

import javax.swing.*;
import java.awt.*;

public class LoginGUI extends JFrame{
    JTextField txtUsername;
    JPasswordField txtPassword;
    JButton btnLogin, btnDaftar, btnLupa;

    LoginService loginService = new LoginService();

    public LoginGUI(){
        setTitle("SELAMAT DATANG DI KLINIK MINI SOFTGIRLL");
        setSize(350, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(4,2,10,10));

        add(new JLabel("Username"));
        txtUsername = new JTextField();
        add(txtUsername);

        add(new JLabel("Password"));
        txtPassword = new JPasswordField();
        add(txtPassword);

        add(new JLabel(" "));
        btnLogin = new JButton("Login");
        add(btnLogin);

        btnDaftar = new JButton("Daftar");
        btnLupa = new JButton("Lupa Password");

        add(btnDaftar);
        add(btnLupa);

        btnDaftar.addActionListener(e -> formDaftar());
        btnLupa.addActionListener(e -> lupaPassword());
        btnLogin.addActionListener(e -> prosesLogin());

    }

    private void prosesLogin(){
        String username = txtUsername.getText();
        String password = new String(txtPassword.getPassword());

        User user = loginService.login(username, password);

        if (user == null){
            JOptionPane.showConfirmDialog(this,
                    "Login Gagal!",
                    "Erorr",
                    JOptionPane.ERROR_MESSAGE);
        }else {
            JOptionPane.showMessageDialog(this,
                    "Login berhasil sebagai " + user.getRole());

            dispose();

            switch (user.getRole()){
                case "ADMIN" :
                    new AdminGUI(user).setVisible(true);
                    break;
                case "DOKTER" :
                    String[] pilihan = {"Dokter Umum","Dokter Anak","Dokter Gigi"};
                    String jenis = (String) JOptionPane.showInputDialog(
                            null,
                            "Pilih jenis dokter:",
                            "Spesialis Dokter",
                            JOptionPane.QUESTION_MESSAGE,
                            null,
                            pilihan,
                            pilihan[0]
                    );

                    if (jenis != null)
                        new DokterGUI(user, jenis).setVisible(true);                    break;
                case "USER" :
                    new PasienGUI(user).setVisible(true);
                    break;
            }
        }
    }

    private void formDaftar() {
        String username = JOptionPane.showInputDialog(this, "Username baru:");
        String password = JOptionPane.showInputDialog(this, "Password:");

        if (username == null || password == null) return;

        boolean sukses = loginService.daftarPasien(username, password);

        if (sukses) {
            JOptionPane.showMessageDialog(this, "Pendaftaran berhasil!");
        } else {
            JOptionPane.showMessageDialog(this, "Username sudah digunakan!");
        }
    }

    private void lupaPassword() {
        String username = JOptionPane.showInputDialog(this, "Masukkan username:");

        if (username == null) return;

        String pass = loginService.lupaPassword(username);

        if (pass != null) {
            JOptionPane.showMessageDialog(this, "Password anda: " + pass);
        } else {
            JOptionPane.showMessageDialog(this, "Akun tidak ditemukan!");
        }
    }

}
