package service;

import java.util.List;

public interface DataService <T>{
    void tambah(T data);
    List<T> getAll();
    void hapus(T index);
}
