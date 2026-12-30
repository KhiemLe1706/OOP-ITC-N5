package chuong2;

public class phpbt7 {
    public static void main(String[] args) {
        //Khoi tao 2 san pham
        phpbt6 sp1 = new phpbt6();
        phpbt6 sp2 = new phpbt6();
        //Nhap thong tin 2 san pham
        System.out.println("Thong tin san pham 1");
        sp1.nhap();
        System.out.println("Thong tin san pham 2");
        sp2.nhap();
        //Xuat 2 thong tin san pham
        System.out.println("THONG TIN SAN PHAM 1:");
        sp1.xuat();
        System.out.println("THONG TIN SAN PHAM 2");
        sp2.xuat();
    }
}
 