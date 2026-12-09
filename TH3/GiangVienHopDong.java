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

    public double tinhLuong() {
        return soGioDay * 250000;
    }

    public void hienThi() {
        System.out.println("Hop dong - Ma: " + maGV + ", Ten: " + hoTen + ", Noi CT: " + noiCongTac + ", Luong: " + tinhLuong());
    }

    public String toText() {
        return "HD," + maGV + "," + hoTen + "," + soGioDay + "," + noiCongTac;
    }
}
