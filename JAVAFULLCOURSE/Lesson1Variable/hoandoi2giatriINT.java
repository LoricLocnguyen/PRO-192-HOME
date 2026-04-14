import java.util.Scanner;

public class hoandoi2giatriINT {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner (System.in);
        System.out.print("Nhap gia tri a : ");
        int a = sc.nextInt();
        Scanner s = new Scanner (System.in);
        System.out.print("Nhap gia tri b : ");
        int b = sc.nextInt();
        int temp = a ;
        a = b;
        b = temp;
    System.out.println("a=" + a + ", b = "+b);
        sc.close();
        s.close();
    }
}
