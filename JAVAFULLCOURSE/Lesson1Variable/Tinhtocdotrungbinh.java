
import java.util.Scanner;

public class Tinhtocdotrungbinh {
 public static void main (String[] args ) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Nhap km : ");
     double km = sc.nextDouble();
     System.out.println("Nhap thoi gian(gio) : ");
     double thoigian = sc.nextDouble();
     double tocdotrungbinh = km / thoigian;
    System.out.println("Toc do trung binh : " + String.format("%.2f",tocdotrungbinh)+ "km/h");

 }    
}
