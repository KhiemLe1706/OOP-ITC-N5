package chuong2;

    public class phpbt8 {
    // Khai bao thuoc tinh
    public String tenSp;
    public double donGia;
    public double giamGia;

    // Ham tao 1: gom 3 tham so (co giam gia)
    public phpbt8(String tenSp, double donGia, double giamGia) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.giamGia = giamGia;
    }
    // Ham tao 2: gom 2 tham so (ngam hieu khong giam gia)
    public phpbt8(String tenSp, double donGia) {
        this(tenSp, donGia, 0);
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
        // Tao san pham 1 co giam gia (dung ham tao 3 tham so)
        phpbt8 sp1 = new phpbt8("Laptop Gaming", 20000000, 1500000);

        // Tao san pham 2 khong giam gia (dung ham tao 2 tham so)
        phpbt8 sp2 = new phpbt8("Chuot khong day", 500000);

        // Xuat thong tin 2 san pham
        System.out.println("=== SAN PHAM 1 (CO GIAM GIA) ===");
        sp1.xuat();

        System.out.println("\n=== SAN PHAM 2 (KHONG GIAM GIA) ===");
        sp2.xuat();
    }
}
