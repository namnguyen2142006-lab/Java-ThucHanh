package baitapgiangvien;

public abstract class GiangVien implements IAction {
    private String maGV;
    private String hoTen;
    private int soGioDay;

    public GiangVien() {
    }

    public GiangVien(String maGV, String hoTen, int soGioDay) throws IllegalArgumentException {
        setMaGV(maGV);
        setHoTen(hoTen);
        setSoGioDay(soGioDay);
    }

    public String getMaGV() {
        return maGV;
    }

    public void setMaGV(String maGV) throws IllegalArgumentException {
        if (maGV == null || maGV.trim().isEmpty()) {
            throw new IllegalArgumentException("Ma giang vien khong duoc de trong!");
        }
        this.maGV = maGV;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) throws IllegalArgumentException {
        if (hoTen == null || hoTen.trim().isEmpty()) {
            throw new IllegalArgumentException("Ho ten khong duoc de trong!");
        }
        this.hoTen = hoTen;
    }

    public int getSoGioDay() {
        return soGioDay;
    }

    public void setSoGioDay(int soGioDay) throws IllegalArgumentException {
        if (soGioDay < 0) {
            throw new IllegalArgumentException("So gio day khong duoc am!");
        }
        this.soGioDay = soGioDay;
    }

    @Override
    public abstract double tinhLuong();

    @Override
    public abstract void hienThi();
}
