package chuong2;

public class phpbt12 {
    // Khai bao thuoc tinh private (mac dinh 1.0)
    private double chieuDai = 1.0;
    private double chieuRong = 1.0;
    // Ham khoi tao mac dinh
    public phpbt12() {
        this.chieuDai = 1.0;
        this.chieuRong = 1.0;
    }
    // Ham khoi tao 2 tham so
    public phpbt12(double chieuDai, double chieuRong) {
        this.setChieuDai(chieuDai);
        this.setChieuRong(chieuRong);
    }
    // Getter va Setter
    public double getChieuDai() {
        return this.chieuDai;
    }
    public void setChieuDai(double chieuDai) {
        if (chieuDai > 0) {
            this.chieuDai = chieuDai;
        } else {
            System.out.println("Loi: Chieu dai phai lon hon 0!");
        }
    }
    public double getChieuRong() {
        return this.chieuRong;
    }
    public void setChieuRong(double chieuRong) {
        if (chieuRong > 0) {
            this.chieuRong = chieuRong;
        } else {
            System.out.println("Loi: Chieu rong phai lon hon 0!");
        }
    }
    // Tinh chu vi
    public double tinhChuVi() {
        return (this.chieuDai + this.chieuRong) * 2;
    }
    // Tinh dien tich
    public double tinhDienTich() {
        return this.chieuDai * this.chieuRong;
    }
    // Kiem tra hinh vuong
    public boolean kiemTraHinhVuong() {
        return this.chieuDai == this.chieuRong;
    }
    // Ham main
    public static void main(String[] args) {
        phpbt12 hcn = new phpbt12(5.0, 5.0);
        System.out.println("Chieu dai: " + hcn.getChieuDai());
        System.out.println("Chieu rong: " + hcn.getChieuRong());
        System.out.println("Chu vi: " + hcn.tinhChuVi());
        System.out.println("Dien tich: " + hcn.tinhDienTich());
        System.out.println("La hinh vuong? " + hcn.kiemTraHinhVuong());
    }
}