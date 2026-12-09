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

    public double tinhLuong() {
        int gioVuot = soGioDay - soGioQuyDinh;
        if (gioVuot < 0) {
            gioVuot = 0;
        }
        return luongCung + gioVuot * 200000;
    }

    public void hienThi() {
        System.out.println("Bien che - Ma: " + maGV + ", Ten: " + hoTen + ", Gio day: " + soGioDay + ", Luong: " + tinhLuong());
    }

    public String toText() {
        return "BC," + maGV + "," + hoTen + "," + soGioDay + "," + luongCung + "," + soGioQuyDinh;
    }
}
