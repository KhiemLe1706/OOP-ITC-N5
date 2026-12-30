package chuong2;

public class phpbt13 {
    // Khai bao thuoc tinh private
    private String maNhanVien;
    private String hoTen;
    private double luongCoBan;
    private int soNgayCong;
    // Ham khoi tao mac dinh
    public phpbt13() {
        this.maNhanVien = "";
        this.hoTen = "";
        this.luongCoBan = 0;
        this.soNgayCong = 0;
    }
    // Ham khoi tao day du tham so
    public phpbt13(String maNhanVien, String hoTen, double luongCoBan, int soNgayCong) {
        this.maNhanVien = maNhanVien;
        this.hoTen = hoTen;
        this.setLuongCoBan(luongCoBan);
        this.setSoNgayCong(soNgayCong);
    }
    // Getter va Setter
    public String getMaNhanVien() {
        return this.maNhanVien;
    }
    public void setMaNhanVien(String maNhanVien) {
        this.maNhanVien = maNhanVien;
    }
    public String getHoTen() {
        return this.hoTen;
    }
    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }
    public double getLuongCoBan() {
        return this.luongCoBan;
    }
    public void setLuongCoBan(double luongCoBan) {
        if (luongCoBan > 0) {
            this.luongCoBan = luongCoBan;
        } else {
            System.out.println("Loi: Luong co ban phai lon hon 0!");
        }
    }
    public int getSoNgayCong() {
        return this.soNgayCong;
    }
    public void setSoNgayCong(int soNgayCong) {
        if (soNgayCong >= 0 && soNgayCong <= 31) {
            this.soNgayCong = soNgayCong;
        } else {
            System.out.println("Loi: So ngay cong phai tu 0 den 31!");
        }
    }
    // Phuong thuc tinh luong thuc linh
    public double tinhLuongThucLinh() {
        return this.luongCoBan * this.soNgayCong / 26.0;
    }
    // Ham hien thi thong tin nhan vien
    public void hienthi() {
        System.out.println("Ma nhan vien: " + this.maNhanVien);
        System.out.println("Ho ten: " + this.hoTen);
        System.out.println("Luong co ban: " + this.luongCoBan);
        System.out.println("So ngay cong: " + this.soNgayCong);
        System.out.printf("Luong thuc linh: %.2f\n", this.tinhLuongThucLinh());
    }
    // Ham main
    public static void main(String[] args) {
        phpbt13 nv = new phpbt13("NV01", "Le Dinh Khiem", 10000000, 26);
        nv.hienthi();

        System.out.println("\n--- Kiem tra nhap sai ---");
        nv.setLuongCoBan(-500000);
        nv.setSoNgayCong(35);
    }
}