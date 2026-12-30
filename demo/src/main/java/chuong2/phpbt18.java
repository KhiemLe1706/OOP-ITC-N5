package chuong2;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Collections;

public class phpbt18 {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<String> ds = new ArrayList<>();
    public static void main(String[] args) {
        menu();
    }
    static void menu() {
        int chon;
        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Nhap danh sach");
            System.out.println("2. Xuat danh sach");
            System.out.println("3. Xuat ngau nhien");
            System.out.println("4. Sap xep giam dan");
            System.out.println("5. Tim va xoa ho ten");
            System.out.println("6. Ket thuc");
            System.out.print("Ban chon: ");
            chon = sc.nextInt();
            sc.nextLine();
            switch (chon) {
                case 1: nhap(); break;
                case 2: xuat(); break;
                case 3: ngaunhien(); break;
                case 4: sapxep(); break;
                case 5: xoa(); break;
                case 6: System.out.println("Ket thuc!"); break;
                default: System.out.println("Lua chon khong hop le!");
            }
        } while (chon != 6);
    }
    static void nhap() {
        System.out.print("Nhap so nguoi: ");
        int n = sc.nextInt();
        sc.nextLine();
        ds.clear();
        for (int i = 0; i < n; i++) {
            System.out.print("Nhap ho ten " + (i + 1) + ": ");
            ds.add(sc.nextLine());
        }
    }
    static void xuat() {
        if (ds.isEmpty()) {
            System.out.println("Danh sach rong!");
        } else {
            for (String ten : ds) {
                System.out.println(ten);
            }
        }
    }
    static void ngaunhien() {
        Collections.shuffle(ds);
        xuat();
    }
    static void sapxep() {
        Collections.sort(ds, Collections.reverseOrder());
        xuat();
    }
    static void xoa() {
        System.out.print("Nhap ho ten can xoa: ");
        String ten = sc.nextLine();
        for (int i = 0; i < ds.size(); i++) {
            if (ds.get(i).equalsIgnoreCase(ten)) {
                ds.remove(i);
                System.out.println("Da xoa!");
                return;
            }
        }
        System.out.println("Khong tim thay!");
    }
}