package chuong2;

import java.util.Scanner;

public class phpbt4 {
    // Khai bao thuoc tinh
    String ten;
    double diemToan;
    double diemHoa;

    // Constructor nhan 3 tham so
    public phpbt4(String ten, double diemToan, double diemHoa) {
        this.ten = ten;
        this.diemToan = diemToan;
        this.diemHoa = diemHoa;
    }

    // Phuong thuc tinh diem trung binh
    public double tinhDTB() {
        return (this.diemToan + this.diemHoa) / 2.0;
    }

    // Ham main
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)){

        System.out.print("Nhap ten sinh vien: ");
        String ten = sc.nextLine();
        System.out.print("Nhap diem Toan: ");
        double toan = sc.nextDouble();
        System.out.print("Nhap diem Hoa: ");
        double hoa = sc.nextDouble();

        phpbt4 sv = new phpbt4(ten, toan, hoa);
        System.out.println("Sinh vien: " + sv.ten);
        System.out.println("Diem trung binh: " + sv.tinhDTB());
    }
}
}