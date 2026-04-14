
import java.util.Scanner;

public class Doigiaythanhgiophutgiay {
    public static void main(String[]args){
   Scanner sc = new Scanner(System.in);
    System.out.println("Nhap tong so giay : ");
    int tonggiay = sc.nextInt();

    int gio = tonggiay / 3600;
    int phut = (tonggiay % 3600 ) / 60;
    int giay = tonggiay % 60 ;
     System.out.println("Ketqua: " + String.format("%02d:%02d:%02d", gio, phut, giay));

    }
    
}
