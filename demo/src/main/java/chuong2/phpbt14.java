package chuong2;

import java.util.ArrayList;
import java.util.Scanner;

public class phpbt14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> ds = new ArrayList<>();
        System.out.print("Nhap n: ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print("Nhap so thu " + (i + 1) + ": ");
            ds.add(sc.nextInt());
        }
        System.out.println("Danh sach: " + ds);
        System.out.println("So phan tu: " + ds.size());
    }
}