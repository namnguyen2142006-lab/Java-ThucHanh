package baitapgiangvien;

import java.util.ArrayList;
import java.util.Scanner;

public class MainConsole {
    public static void main(String[] args) {
        ArrayList<GiangVien> ls = new ArrayList<GiangVien>();
        Management sm = new Management();
        Scanner sc = new Scanner(System.in);
        int stop = 0, choice = 0;

        try {
            while (stop == 0) {
                sm.menu();
                choice = sc.nextInt();
                switch (choice) {
                    case 0: stop = 1; break;
                    case 1: sm.input(ls); break;
                    case 2: sm.print(ls); break;
                    case 3: sm.add(ls); break;
                    case 4: sm.save(ls); break;
                    case 5: sm.load(ls); break;
                    case 6: sm.delete(ls); break;
                    default: break;
                }
            }
        } catch (Exception e) {
            System.out.println(e.toString());
            e.printStackTrace();
        }
    }
}
