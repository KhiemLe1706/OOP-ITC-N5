package chuong2;

import java.util.Scanner;

public class phpbt5 {
    // Thuoc tinh
    int Dai;  // Chieu dai
    int Rong; // Chieu rong

    // Constructor mac dinh
    public phpbt5() {
        this.Dai = 0;
        this.Rong = 0;
    }

    // Constructor co tham so
    public phpbt5(int dai, int rong) {
        this.Dai = dai;
        this.Rong = rong;
    }

    // Phuong thuc nhap kich thuoc HCN tu ban phim
    public void nhap_hcn() {
        try(Scanner sc = new Scanner(System.in)){
        System.out.print("Nhap chieu dai: ");
        this.Dai = sc.nextInt();
        System.out.print("Nhap chieu rong: ");
        this.Rong = sc.nextInt();
    }
    }
    // Phuong thuc tra ve dien tich HCN
    public int dien_tich() {
        return this.Dai * this.Rong;
    }

    // Phuong thuc kiem tra hinh vuong hay hinh chu nhat
    public void isSquare() {
        if (this.Dai == this.Rong) {
            System.out.println("Ban Vua Nhap Hinh Vuong");
        } else {
            System.out.println("Ban Vua Nhap Hinh Chu Nhat");
        }
    }

    // Ham main
    public static void main(String[] args) {
        // Cach 1: Dung constructor mac dinh va nhap tu ban phim
        phpbt5 hcn1 = new phpbt5();
        hcn1.nhap_hcn();
        hcn1.isSquare();
        System.out.println("Dien tich = " + hcn1.dien_tich());

        // Cach 2: Dung constructor co tham so
        phpbt5 hcn2 = new phpbt5(5, 5);
        System.out.println("\n--- Kiem tra hcn2 (5, 5) ---");
        hcn2.isSquare();
        System.out.println("Dien tich = " + hcn2.dien_tich());
    }
}