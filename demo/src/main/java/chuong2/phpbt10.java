package chuong2;

public class phpbt10 {
    // Khai bao thuoc tinh private
    private String maSinhVien;
    private String hoTen;
    private int tuoi;
    private double diemTrungBinh;
    // Ham khoi tao khong tham so
    public phpbt10() {
        this.maSinhVien = "";
        this.hoTen = "";
        this.tuoi = 18;
        this.diemTrungBinh = 0.0;
    }
    // Ham khoi tao day du tham so
    public phpbt10(String maSinhVien, String hoTen, int tuoi, double diemTrungBinh) {
        this.maSinhVien = maSinhVien;
        this.hoTen = hoTen;
        this.setTuoi(tuoi);
        this.setDiemTrungBinh(diemTrungBinh);
    }
    // Getter va Setter
    public String getMaSinhVien() {
        return this.maSinhVien;
    }
    public void setMaSinhVien(String maSinhVien) {
        this.maSinhVien = maSinhVien;
    }
    public String getHoTen() {
        return this.hoTen;
    }
    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }
    public int getTuoi() {
        return this.tuoi;
    }
    public void setTuoi(int tuoi) {
        if (tuoi >= 18 && tuoi <= 100) {
            this.tuoi = tuoi;
        } else {
            System.out.println("Loi: Tuoi phai tu 18 den 100!");
        }
    }
    public double getDiemTrungBinh() {
        return this.diemTrungBinh;
    }
    public void setDiemTrungBinh(double diemTrungBinh) {
        if (diemTrungBinh >= 0.0 && diemTrungBinh <= 10.0) {
            this.diemTrungBinh = diemTrungBinh;
        } else {
            System.out.println("Loi: Diem trung binh phai tu 0.0 den 10.0!");
        }
    }
    // Phuong thuc xep loai hoc luc
    public String xepLoaiHocLuc() {
        if (this.diemTrungBinh >= 8.0) {
            return "Gioi";
        } else if (this.diemTrungBinh >= 6.5) {
            return "Kha";
        } else if (this.diemTrungBinh >= 5.0) {
            return "Trung binh";
        } else {
            return "Yeu";
        }
    }
    // Phuong thuc hien thi thong tin
    public void hienThiThongTin() {
        System.out.println("Ma SV: " + this.maSinhVien);
        System.out.println("Ho ten: " + this.hoTen);
        System.out.println("Tuoi: " + this.tuoi);
        System.out.println("Diem TB: " + this.diemTrungBinh);
        System.out.println("Xep loai: " + this.xepLoaiHocLuc());
    }
    // Ham main
    public static void main(String[] args) {
        phpbt10 sv = new phpbt10("501260273", "Le Dinh Khiem", 18, 8.5);
        sv.hienThiThongTin();
        System.out.println("\n--- Kiem tra nhap sai ---");
        sv.setTuoi(15);
        sv.setDiemTrungBinh(12.0);
    }
}