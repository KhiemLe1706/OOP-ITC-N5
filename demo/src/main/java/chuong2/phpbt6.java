package chuong2;

import java.util.Scanner;
public class phpbt6 {
    // Khai bao thuoc tinh
    public String tenSp;
    public double donGia;
    public double giamGia;

    // Phuong thuc tinh thue nhap khau (10% don gia)
    public double getThueNhapKhau() {
        return this.donGia * 0.1;
    }

    // Phuong thuc nhap thong tin san pham
    public void nhap() {
       Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ten san pham: ");
        this.tenSp = sc.nextLine();
        System.out.print("Nhap don gia: ");
        this.donGia = sc.nextDouble();
        System.out.print("Nhap giam gia: ");
        this.giamGia = sc.nextDouble();
    
    }
    // Phuong thuc xuat thong tin san pham
    public void xuat() {
        System.out.println("Ten san pham: " + this.tenSp);
        System.out.println("Don gia: " + this.donGia);
        System.out.println("Giam gia: " + this.giamGia);
        System.out.println("Thue nhap khau: " + this.getThueNhapKhau());
    }

public static void main(String[] args){
    phpbt6 sp = new phpbt6();
    sp.nhap();
    System.out.println("\n---Thong Tin San Pham---");
    sp.xuat();
}}