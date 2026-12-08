package baitapgiangvien;

public class GiangVienBienChe extends GiangVien {
    private double luongCung;
    private int soGioQuyDinh;

    public GiangVienBienChe() {
    }

    public GiangVienBienChe(String maGV, String hoTen, int soGioDay, double luongCung, int soGioQuyDinh) throws IllegalArgumentException {
        super(maGV, hoTen, soGioDay);
        setLuongCung(luongCung);
        setSoGioQuyDinh(soGioQuyDinh);
    }

    public double getLuongCung() {
        return luongCung;
    }

    public void setLuongCung(double luongCung) throws IllegalArgumentException {
        if (luongCung < 0) {
            throw new IllegalArgumentException("Luong cung khong duoc am!");
        }
        this.luongCung = luongCung;
    }

    public int getSoGioQuyDinh() {
        return soGioQuyDinh;
    }

    public void setSoGioQuyDinh(int soGioQuyDinh) throws IllegalArgumentException {
        if (soGioQuyDinh <= 0) {
            throw new IllegalArgumentException("So gio quy dinh phai lon hon 0!");
        }
        this.soGioQuyDinh = soGioQuyDinh;
    }

    @Override
    public double tinhLuong() {
        if (getSoGioDay() > soGioQuyDinh) {
            int gioVuot = getSoGioDay() - soGioQuyDinh;
            return luongCung + (gioVuot * 150000);
        }
        return luongCung;
    }

    @Override
    public void hienThi() {
        System.out.printf("GV Bien Che: %s - %s - Luong: %,.0f VND%n",
                getMaGV(), getHoTen(), tinhLuong());
    }
}
