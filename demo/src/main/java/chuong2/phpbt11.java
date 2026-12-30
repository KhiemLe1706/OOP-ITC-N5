package chuong2;

public class phpbt11 {
    // Khai bao thuoc tinh private
    private String maSanPham;
    private String tenSanPham;
    private double donGia;
    private int soLuongTonKho;
    // Ham khoi tao
    public phpbt11(String maSanPham, String tenSanPham, double donGia, int soLuongTonKho) {
        this.maSanPham = maSanPham;
        this.tenSanPham = tenSanPham;
        this.setDonGia(donGia);
        this.setSoLuongTonKho(soLuongTonKho);
    }
    // Getter va Setter
    public String getMaSanPham() {
        return this.maSanPham;
    }
    public void setMaSanPham(String maSanPham) {
        this.maSanPham = maSanPham;
    }
    public String getTenSanPham() {
        return this.tenSanPham;
    }
    public void setTenSanPham(String tenSanPham) {
        this.tenSanPham = tenSanPham;
    }
    public double getDonGia() {
        return this.donGia;
    }
    public void setDonGia(double donGia) {
        if (donGia > 0) {
            this.donGia = donGia;
        } else {
            System.out.println("Loi: Don gia phai lon hon 0!");
        }
    }
    public int getSoLuongTonKho() {
        return this.soLuongTonKho;
    }
    public void setSoLuongTonKho(int soLuongTonKho) {
        if (soLuongTonKho >= 0) {
            this.soLuongTonKho = soLuongTonKho;
        } else {
            System.out.println("Loi: So luong ton kho khong duoc nho hon 0!");
        }
    }
    // Tinh tong gia tri ton kho
    public double tinhTongGiaTriTonKho() {
        return this.donGia * this.soLuongTonKho;
    }
    // Phuong thuc ban hang
    public void banHang(int soLuongBan) {
        if (soLuongBan <= 0) {
            System.out.println("So luong ban khong hop le!");
        } else if (soLuongBan <= this.soLuongTonKho) {
            this.soLuongTonKho -= soLuongBan;
            System.out.println("Ban thanh cong " + soLuongBan + " san pham. Ton kho con lai: " + this.soLuongTonKho);
        } else {
            System.out.println("Het hang! (Ton kho chi con " + this.soLuongTonKho + ")");
        }
    }
    // Ham main
    public static void main(String[] args) {
        phpbt11 sp = new phpbt11("SP01", "Tai nghe Bluetooth", 350000, 10);
        System.out.println("Tong gia tri ton kho: " + sp.tinhTongGiaTriTonKho());
        sp.banHang(4);
        sp.banHang(8);
        System.out.println("Tong gia tri ton kho sau khi ban: " + sp.tinhTongGiaTriTonKho());
    }
}