package baitapgiangvien;

public interface IAction {
    public double tinhLuong();
    public void hienThi();
    public void save(String file) throws Exception;
    public void load(String file) throws Exception;
}
