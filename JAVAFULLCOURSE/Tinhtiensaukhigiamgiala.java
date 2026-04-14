
import java.util.Scanner;

public class Tinhtiensaukhigiamgiala {
    public static void main(String[] args ){
     
    Scanner sc = new Scanner(System.in);
    System.out.print("Nhap gia goc : ");
    double giaGoc = sc.nextDouble();

    System.out.print("Giam gia bao nhieu (%) : ");
    double giamgia = sc.nextDouble();
      double Tiengiam =  giaGoc*(giamgia/100);
      double sotienphaitra  = giaGoc -  Tiengiam;
    System.out.println("So tien giam : " + Tiengiam );
    System.out.println("So tien phai tra : "+sotienphaitra);

    }
    
}
