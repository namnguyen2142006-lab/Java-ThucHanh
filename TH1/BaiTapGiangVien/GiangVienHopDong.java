package baitapgiangvien;

public class GiangVienHopDong extends GiangVien {
    private String noiCongTac;

    public GiangVienHopDong() {
    }

    public GiangVienHopDong(String maGV, String hoTen, int soGioDay, String noiCongTac) {
        super(maGV, hoTen, soGioDay);
        this.noiCongTac = noiCongTac;
    }

    public String getNoiCongTac() {
        return noiCongTac;
    }

    public void setNoiCongTac(String noiCongTac) {
        this.noiCongTac = noiCongTac;
    }

    // Phải dùng getSoGioDay()
    public double tinhLuong() {
        return getSoGioDay() * 200000;
    }

    // Phải dùng getMaGV() và getHoTen()
    public void hienThi() {
        System.out.println("GV Hop Dong: " + getMaGV() + " - " + getHoTen() + " - Noi cong tac: " + noiCongTac + " - Luong: " + tinhLuong());
    }
}
