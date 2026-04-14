
import java.util.Scanner ;

public class khaibaobiendoubleinragiatri {
    public static void main(String[] args ){
        double pi = 3.1415;
        double r;
        Scanner s = new Scanner (System.in); // công cụ đọc dữ liệu từ bàn phím 
        System.out.print("Nhap ban kinh hinh tron la : "); // không có + r vì chưa có giá trị nào ở đây 
         r = s.nextDouble(); // đọc số thực người dùng gõ vào bàn phím đưa vào biến r 
        double dientich = pi * r * r;
        System.out.print("Dien tich hinh tron la "+ dientich); // thiếu s để in giá trị ra 
    }
}

