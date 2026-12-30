package chuong2;

import java.util.ArrayList;
import java.util.Scanner;

public class phpbt16 {
    public static void main(String[] args) {
      try(  Scanner sc = new Scanner(System.in)){
        ArrayList<String> ds = new ArrayList<>();

        System.out.print("Nhap so sinh vien: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("Nhap ho ten SV " + (i + 1) + ": ");
            String ten = sc.nextLine();
            ds.add(ten);
        }

        System.out.println("Danh sach sinh vien:");
        for (String ten : ds) {
            System.out.println(ten);
        }

        System.out.println("Tong so sinh vien: " + ds.size());
    }
}
}