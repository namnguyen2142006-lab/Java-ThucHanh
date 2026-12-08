package baitapgiangvien;

public class Main {

    public static void main(String[] args) {
        GiangVienBienChe gv1 = new GiangVienBienChe("GV01", "Nguyen Van An", 50, 10000000, 40);
        GiangVienHopDong gv2 = new GiangVienHopDong("GV02", "Tran Thi Binh", 30, "Cong ty FPT");

        gv1.hienThi();
        gv2.hienThi();
    }
}
