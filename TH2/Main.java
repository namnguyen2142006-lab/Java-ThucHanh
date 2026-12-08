package baitapgiangvien;

public class Main {
    public static void main(String[] args) {
        // Truong hop 1: Du lieu hop le
        try {
            GiangVien gv1 = new GiangVienBienChe("GV01", "Nguyen Van An", 50, 10000000, 40);
            GiangVien gv2 = new GiangVienHopDong("GV02", "Tran Thi Binh", 30, "Cong ty FPT");

            gv1.hienThi();
            gv2.hienThi();
        } catch (IllegalArgumentException e) {
            System.out.println("Loi du lieu: " + e.getMessage());
        } finally {
            System.out.println("Hoan thanh kiem tra truong hop 1.\n");
        }

        // Truong hop 2: Co tinh nhap sai (so gio day am) de demo bat ngoai le
        try {
            GiangVien gv3 = new GiangVienBienChe("GV03", "Le Van Cuong", -10, 8000000, 40);
            gv3.hienThi();
        } catch (IllegalArgumentException e) {
            System.out.println("Bat duoc ngoai le: " + e.getMessage());
        } finally {
            System.out.println("Hoan thanh kiem tra truong hop 2.");
        }
    }
}
