package chuong2;

import java.util.ArrayList;
import java.util.Scanner;

public class phpbt15 {
    public static void main(String[] args) {
     try (Scanner sc = new Scanner(System.in)) {
        ArrayList<Double> ds = new ArrayList<>();
     
        System.out.print("Nhap n: ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print("Nhap so thu " + (i + 1) + ": ");
            ds.add(sc.nextDouble());
        }
     
        double tong = 0;
        for (double x : ds) {
            tong = tong + x;
        }

        System.out.println("Danh sach: " + ds);
        System.out.println("Tong: " + tong);
        if (ds.size() > 0) {
            double tb = tong / ds.size();
            System.out.println("Trung binh: " + tb);
        } else {
            System.out.println("Danh sach rong!");
        }
    }
}
}