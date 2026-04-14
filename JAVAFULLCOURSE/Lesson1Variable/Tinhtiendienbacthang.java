
import java.util.Scanner;

public class Tinhtiendienbacthang {
    public static void main(String[] args ) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so KWH : ");
        int KWH = sc.nextInt();
         int bac1 = Math.min(KWH,50)*1678;
         int bac2 = Math.max(Math.min(KWH,100)-50,0)*1734;
         int bac3 = Math.max(KWH -100 ,0)*2014;
         int tongtien = bac1+bac2+bac3;
         
         System.out.println("Tong so tien la : "+tongtien );
    }
    
}
