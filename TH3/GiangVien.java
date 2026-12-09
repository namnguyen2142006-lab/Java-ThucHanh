package baitapgiangvien;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public abstract class GiangVien implements IAction, Serializable {
    protected String maGV;
    protected String hoTen;
    protected int soGioDay;

    public GiangVien() {
    }

    public GiangVien(String maGV, String hoTen, int soGioDay) {
        this.maGV = maGV;
        this.hoTen = hoTen;
        this.soGioDay = soGioDay;
    }

    public String getMaGV() {
        return maGV;
    }

    public void setMaGV(String maGV) {
        this.maGV = maGV;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public int getSoGioDay() {
        return soGioDay;
    }

    public void setSoGioDay(int soGioDay) {
        this.soGioDay = soGioDay;
    }

    public abstract String toText();

    public void save(String file) throws Exception {
        FileOutputStream fos = new FileOutputStream(file);
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        oos.writeObject(this);
        oos.close();
        fos.close();
    }

    public void load(String file) throws Exception {
        FileInputStream fis = new FileInputStream(file);
        ObjectInputStream ois = new ObjectInputStream(fis);
        GiangVien gv = (GiangVien) ois.readObject();
        this.maGV = gv.maGV;
        this.hoTen = gv.hoTen;
        this.soGioDay = gv.soGioDay;
        ois.close();
        fis.close();
    }
}
