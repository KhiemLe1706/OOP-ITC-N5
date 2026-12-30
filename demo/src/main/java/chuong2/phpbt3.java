package chuong2;

import java.util.Scanner;

public class phpbt3 {
    // Khai bao thuoc tinh
    int x;
    int y;

    // Constructor nhan 2 tham so
    public phpbt3(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Phuong thuc tinh tong 2 so
    public int tinhTong() {
        return this.x + this.y;
    }

    // Ham main
    public static void main(String[] args) {
       try (Scanner sc = new Scanner(System.in)){

        System.out.print("Nhap x: ");
        int x = sc.nextInt();
        System.out.print("Nhap y: ");
        int y = sc.nextInt();

        phpbt3 pt = new phpbt3(x, y);
        System.out.println("Tong 2 so = " + pt.tinhTong());
    }
}
}