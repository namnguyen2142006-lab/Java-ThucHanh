package baitapgiangvien;

public class GiangVienThinhGiang extends GiangVien {
    private String noiCongTac;

    public GiangVienThinhGiang() {
    }

    public GiangVienThinhGiang(String maGV, String hoTen, int soGioDay, String noiCongTac) {
        super(maGV, hoTen, soGioDay);
        this.noiCongTac = noiCongTac;
    }

    public String getNoiCongTac() {
        return noiCongTac;
    }

    public void setNoiCongTac(String noiCongTac) {
        this.noiCongTac = noiCongTac;
    }

    public double tinhLuong() {
        return getSoGioDay() * 200000;
    }

    public void hienThi() {
        System.out.println("GV Thinh Giang: " + getMaGV() + " - " + getHoTen() + " - Noi cong tac: " + noiCongTac + " - Luong: " + tinhLuong());
    }
}
