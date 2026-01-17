package service;

import model.User;
import java.util.ArrayList;
import java.util.List;

public class LoginService {
    private List<User> users = new ArrayList<>();

    public LoginService() {
        users.add(new User("admin", "admin123", "ADMIN"));
        users.add(new User("dokter", "dokter123", "DOKTER"));
    }

    public User login(String username, String password) {
        for (User u : users) {
            if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
                return u;
            }
        }
        return null;
    }

    public boolean daftarPasien(String username, String password) {
        for (User u : users) {
            if (u.getUsername().equals(username)) {
                return false; // username sudah ada
            }
        }
        users.add(new User(username, password, "USER"));
        return true;
    }

    public String lupaPassword(String username) {
        for (User u : users) {
            if (u.getUsername().equals(username)
                    && u.getRole().equals("USER")) {
                return u.getPassword();
            }
        }
        return null;
    }
}
