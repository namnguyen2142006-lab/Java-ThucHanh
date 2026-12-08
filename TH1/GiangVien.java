package baitapgiangvien;

public class GiangVien {
    // Đổi toàn bộ sang private (của riêng lớp cha)
    private String maGV;
    private String hoTen;
    private int soGioDay;

    public GiangVien() {
    }

    public GiangVien(String maGV, String hoTen, int soGioDay) {
        this.maGV = maGV;
        this.hoTen = hoTen;
        this.soGioDay = soGioDay;
    }

    // Các hàm Get và Set này rất quan trọng để lớp con lấy được dữ liệu
    public String getMaGV() {
        return maGV;
    }

    public void setMaGV(String maGV) {
        this.maGV = maGV;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public int getSoGioDay() {
        return soGioDay;
    }

    public void setSoGioDay(int soGioDay) {
        this.soGioDay = soGioDay;
    }

    public double tinhLuong() {
        return 0;
    }

    public void hienThi() {
        System.out.println("Ma GV: " + maGV + " - Ho ten: " + hoTen + " - So gio: " + soGioDay);
    }
}
