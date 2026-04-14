
import  java.util.Scanner;

public class CelsiusSANGFahrenheit {
    public static void main(String[] args){
    double Celsius ;
    Scanner sc = new Scanner(System.in);
    System.out.print("Nhap Celsius : ");
    Celsius = sc.nextDouble();
    double Fahrenheit =  Celsius*9/5 + 32;
    System.out.println("Gia tri cua Celsius  : " + Celsius);
    System.out.println("Gia tri cua Fahrenheit  sau khi chuyen doi la : " + Fahrenheit);
    }
    
}
