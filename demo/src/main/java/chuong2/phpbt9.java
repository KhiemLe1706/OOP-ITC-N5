package chuong2;

public class phpbt9 {
    // Khai bao thuoc tinh private
    private String tenSp;
    private double donGia;
    private double giamGia;

    // Ham tao 3 tham so
    public phpbt9(String tenSp, double donGia, double giamGia) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.giamGia = giamGia;
    }

    // Ham tao 2 tham so
    public phpbt9(String tenSp, double donGia) {
        this(tenSp, donGia, 0);
    }

    // Getter va Setter
    public String getTenSp() {
        return this.tenSp;
    }

    public void setTenSp(String tenSp) {
        this.tenSp = tenSp;
    }

    public double getDonGia() {
        return this.donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public double getGiamGia() {
        return this.giamGia;
    }

    public void setGiamGia(double giamGia) {
        this.giamGia = giamGia;
    }

    // Phuong thuc tinh thue (private)
    private double getThueThuNhap() {
        return this.donGia * 0.1;
    }

    // Phuong thuc xuat thong tin (public)
    public void xuat() {
        System.out.println("Ten san pham: " + this.tenSp);
        System.out.println("Don gia: " + this.donGia);
        System.out.println("Giam gia: " + this.giamGia);
        System.out.println("Thue thu nhap: " + this.getThueThuNhap());
    }

    // Ham main
    public static void main(String[] args) {
        phpbt9 sp = new phpbt9("Ban phim co", 1200000, 100000);
        sp.xuat();

        // Cap nhat thong tin qua setter
        sp.setDonGia(1500000);
        System.out.println("\n--- Sau khi cap nhat gia ---");
        System.out.println("Ten SP (qua getter): " + sp.getTenSp());
        sp.xuat();
    }
}