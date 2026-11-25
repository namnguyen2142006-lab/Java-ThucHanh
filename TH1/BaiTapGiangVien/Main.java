package baitapgiangvien;

public class Main {

    public static void main(String[] args) {
        GiangVienCoHuu gv1 = new GiangVienCoHuu("GV01", "Nguyen Van An", 50, 10000000, 40);
        GiangVienThinhGiang gv2 = new GiangVienThinhGiang("GV02", "Tran Thi Binh", 30, "Cong ty FPT");

        gv1.hienThi();
        gv2.hienThi();
    }
}
