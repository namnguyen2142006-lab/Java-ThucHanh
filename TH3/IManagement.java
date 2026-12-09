package baitapgiangvien;

import java.util.ArrayList;

public interface IManagement {
    public void menu();
    public void input(ArrayList<GiangVien> ls) throws Exception;
    public void print(ArrayList<GiangVien> ls);
    public void add(ArrayList<GiangVien> ls) throws Exception;
    public void delete(ArrayList<GiangVien> ls) throws Exception;
    public void save(ArrayList<GiangVien> ls, String file, boolean isText) throws Exception;
    public void save(ArrayList<GiangVien> ls) throws Exception;
    public void load(ArrayList<GiangVien> ls, String file, boolean isText) throws Exception;
    public void load(ArrayList<GiangVien> ls) throws Exception;
}
