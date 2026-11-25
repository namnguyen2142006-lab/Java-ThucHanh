package baitapgiangvien;

public class GiangVienCoHuu extends GiangVien {
    private double luongCung;
    private int soGioQuyDinh;

    public GiangVienCoHuu() {
    }

    public GiangVienCoHuu(String maGV, String hoTen, int soGioDay, double luongCung, int soGioQuyDinh) {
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
        if (getSoGioDay() > soGioQuyDinh) {
            int gioVuot = getSoGioDay() - soGioQuyDinh;
            return luongCung + (gioVuot * 150000);
        } else {
            return luongCung;
        }
    }

    public void hienThi() {
        System.out.println("GV Co Huu: " + getMaGV() + " - " + getHoTen() + " - Luong: " + tinhLuong());
    }
}
