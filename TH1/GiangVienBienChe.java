package baitapgiangvien;

public class GiangVienBienChe extends GiangVien {
    private double luongCung;
    private int soGioQuyDinh;

    public GiangVienBienChe() {
    }

    public GiangVienBienChe(String maGV, String hoTen, int soGioDay, double luongCung, int soGioQuyDinh) {
        super(maGV, hoTen, soGioDay);
        this.luongCung = luongCung;
        this.soGioQuyDinh = soGioQuyDinh;
    }

    public double getLuongCung() {
        return luongCung;
    }

    public void setLuongCung(double luongCung) {
        this.luongCung = luongCung;
    }

    public int getSoGioQuyDinh() {
        return soGioQuyDinh;
    }

    public void setSoGioQuyDinh(int soGioQuyDinh) {
        this.soGioQuyDinh = soGioQuyDinh;
    }

    // Phải dùng getSoGioDay() thay vì gọi thẳng soGioDay
    public double tinhLuong() {
        if (getSoGioDay() > soGioQuyDinh) {
            int gioVuot = getSoGioDay() - soGioQuyDinh;
            return luongCung + (gioVuot * 150000);
        } else {
            return luongCung;
        }
    }

    // Phải dùng getMaGV() và getHoTen()
    public void hienThi() {
        System.out.println("GV Bien Che: " + getMaGV() + " - " + getHoTen() + " - Luong: " + tinhLuong());
    }
}
