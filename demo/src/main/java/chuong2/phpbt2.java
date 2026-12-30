package chuong2;

import java.util.Scanner;

public class phpbt2 {
    // Khai bao thuoc tinh
    String hoTen;
    String cccd;

    // Constructor mac dinh
    public phpbt2() {
        this.hoTen = "";
        this.cccd = "";
    }

    // Constructor co tham so
    public phpbt2(String hoTen, String cccd) {
        this.hoTen = hoTen;
        this.cccd = cccd;
    }

    // Phuong thuc nhap thong tin
    public void nhap() {
        try (Scanner sc = new Scanner(System.in)){
        System.out.print("Nhap ho ten: ");
        this.hoTen = sc.nextLine();
        System.out.print("Nhap can cuoc cong dan: ");
        this.cccd = sc.nextLine();
    }
    }
    // Phuong thuc xuat thong tin
    public void xuat() {
        System.out.println("Ho ten: " + this.hoTen);
        System.out.println("CCCD: " + this.cccd);
    }

    // Ham main
    public static void main(String[] args) {
        phpbt2 emp = new phpbt2();
        emp.nhap();
        System.out.println("--- Thong tin nhan vien ---");
        emp.xuat();
    }
}