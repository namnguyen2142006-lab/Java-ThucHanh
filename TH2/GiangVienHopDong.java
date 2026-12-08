package baitapgiangvien;

public class GiangVienHopDong extends GiangVien {
    private String noiCongTac;

    public GiangVienHopDong() {
    }

    public GiangVienHopDong(String maGV, String hoTen, int soGioDay, String noiCongTac) throws IllegalArgumentException {
        super(maGV, hoTen, soGioDay);
        setNoiCongTac(noiCongTac);
    }

    public String getNoiCongTac() {
        return noiCongTac;
    }

    public void setNoiCongTac(String noiCongTac) throws IllegalArgumentException {
        if (noiCongTac == null || noiCongTac.trim().isEmpty()) {
            throw new IllegalArgumentException("Noi cong tac khong duoc de trong!");
        }
        this.noiCongTac = noiCongTac;
    }

    @Override
    public double tinhLuong() {
        return getSoGioDay() * 200000;
    }

    @Override
    public void hienThi() {
        System.out.printf("GV Hop Dong: %s - %s - Noi cong tac: %s - Luong: %,.0f VND%n",
                getMaGV(), getHoTen(), noiCongTac, tinhLuong());
    }
}
