package baitapgiangvien;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class Management implements IManagement {
    Scanner sc = new Scanner(System.in);

    public void menu() {
        System.out.println("\n--- MENU QUAN LY GIANG VIEN ---");
        System.out.println("1. Tao moi danh sach (input)");
        System.out.println("2. In danh sach (print)");
        System.out.println("3. Them giang vien (add)");
        System.out.println("4. Ghi danh sach ra file (save)");
        System.out.println("5. Tai danh sach tu file (load)");
        System.out.println("6. Xoa giang vien (delete)");
        System.out.println("0. Thoat");
        System.out.print("Chon: ");
    }

    public void input(ArrayList<GiangVien> ls) throws Exception {
        ls.clear();
        System.out.print("Nhap so luong giang vien: ");
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.println("Nhap giang vien thu " + (i + 1) + ":");
            add(ls);
        }
    }

    public void print(ArrayList<GiangVien> ls) {
        if (ls.size() == 0) {
            System.out.println("Danh sach trong!");
            return;
        }
        for (int i = 0; i < ls.size(); i++) {
            ls.get(i).hienThi();
        }
    }

    public void add(ArrayList<GiangVien> ls) throws Exception {
        System.out.print("Chon loai (1 - Bien che, 2 - Hop dong): ");
        int loai = sc.nextInt();
        sc.nextLine();

        System.out.print("Ma GV: ");
        String ma = sc.nextLine();
        System.out.print("Ho ten: ");
        String ten = sc.nextLine();
        System.out.print("So gio day: ");
        int gio = sc.nextInt();
        sc.nextLine();

        if (loai == 1) {
            System.out.print("Luong cung: ");
            double luong = sc.nextDouble();
            System.out.print("So gio quy dinh: ");
            int gioQD = sc.nextInt();
            sc.nextLine();
            ls.add(new GiangVienBienChe(ma, ten, gio, luong, gioQD));
        } else {
            System.out.print("Noi cong tac: ");
            String noiCT = sc.nextLine();
            ls.add(new GiangVienHopDong(ma, ten, gio, noiCT));
        }
    }

    public void delete(ArrayList<GiangVien> ls) throws Exception {
        System.out.print("Nhap ma GV can xoa: ");
        String maXoa = sc.nextLine();
        for (int i = 0; i < ls.size(); i++) {
            if (ls.get(i).getMaGV().equalsIgnoreCase(maXoa)) {
                ls.remove(i);
                System.out.println("Da xoa thanh cong!");
                return;
            }
        }
        System.out.println("Khong tim thay ma GV!");
    }

    public void save(ArrayList<GiangVien> ls, String file, boolean isText) throws Exception {
        if (isText) {
            FileWriter fw = new FileWriter(file);
            PrintWriter pw = new PrintWriter(fw);
            for (int i = 0; i < ls.size(); i++) {
                pw.println(ls.get(i).toText());
            }
            pw.close();
            fw.close();
            System.out.println("Ghi file van ban thanh cong!");
        } else {
            FileOutputStream fos = new FileOutputStream(file);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(ls);
            oos.close();
            fos.close();
            System.out.println("Ghi file nhi phan thanh cong!");
        }
    }

    public void save(ArrayList<GiangVien> ls) throws Exception {
        System.out.print("Nhap ten file (vd: ds.txt hoac ds.dat): ");
        String file = sc.nextLine();
        boolean isText = file.endsWith(".txt");
        save(ls, file, isText);
    }

    public void load(ArrayList<GiangVien> ls, String file, boolean isText) throws Exception {
        ls.clear();
        if (isText) {
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                if (p[0].equals("BC")) {
                    ls.add(new GiangVienBienChe(p[1], p[2], Integer.parseInt(p[3]), Double.parseDouble(p[4]), Integer.parseInt(p[5])));
                } else if (p[0].equals("HD")) {
                    ls.add(new GiangVienHopDong(p[1], p[2], Integer.parseInt(p[3]), p[4]));
                }
            }
            br.close();
            fr.close();
            System.out.println("Tai file van ban thanh cong!");
        } else {
            FileInputStream fis = new FileInputStream(file);
            ObjectInputStream ois = new ObjectInputStream(fis);
            ArrayList<GiangVien> temp = (ArrayList<GiangVien>) ois.readObject();
            ls.addAll(temp);
            ois.close();
            fis.close();
            System.out.println("Tai file nhi phan thanh cong!");
        }
    }

    public void load(ArrayList<GiangVien> ls) throws Exception {
        System.out.print("Nhap ten file (vd: ds.txt hoac ds.dat): ");
        String file = sc.nextLine();
        boolean isText = file.endsWith(".txt");
        load(ls, file, isText);
    }
}
