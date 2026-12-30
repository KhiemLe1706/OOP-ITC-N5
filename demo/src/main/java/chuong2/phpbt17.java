package chuong2;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Collections;

public class phpbt17 {
    public static void main(String[] args) {
       try(Scanner sc = new Scanner(System.in)){
        ArrayList<Integer> ds = new ArrayList<>();

        System.out.print("Nhap n: ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print("Nhap so thu " + (i + 1) + ": ");
            ds.add(sc.nextInt());
        }

        Collections.sort(ds);
        System.out.println("Tang dan: " + ds);

        Collections.sort(ds, Collections.reverseOrder());
        System.out.println("Giam dan: " + ds);
    }
}
}