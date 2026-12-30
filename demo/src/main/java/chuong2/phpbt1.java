package chuong2;

public class phpbt1 {
    // Khai bao thuoc tinh (Attribute)
    int x;
    int y;

    // Constructor
    public phpbt1() {
        this.x = 0;
        this.y = 0;
    }

    // Khai bao va dinh nghia cac phuong thuc trong class
    public void khoi_gan(int a, int b) {
        this.x = a;
        this.y = b;
    }
    public void di_chuyen(int dx, int dy) {
        this.x += dx;
        this.y += dy;
    }
    public void hien_thi() {
        System.out.print("Toa do: ");
        System.out.print("(x, y) = (" + x + "," + y + ")\n");
    }
    // Ham main
    public static void main(String[] args) {
        phpbt1 p1 = new phpbt1(); // Khai bao doi tuong p1 thuoc lop Point
        // Thao tac voi doi tuong p1
        p1.hien_thi();
        // Khoi gan gia tri cho p1
        p1.khoi_gan(3, 5);
        p1.hien_thi();  
        // Di chuyen p1
        p1.di_chuyen(2, 5);
        p1.hien_thi();

        System.out.print("\n");
    }
}
