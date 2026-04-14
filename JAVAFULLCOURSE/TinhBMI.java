import java.util.Scanner;

public class TinhBMI {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap can nang : ");
        double Cannang = sc.nextDouble();
        System.out.println("Nhap chieu cao(m) : ");
        double Chieucao =sc.nextDouble();
        double BMI = Cannang/(Chieucao*Chieucao);
        System.out.println("BMI cua ban la : " + String.format ("%.2f",BMI));//
    }
    
}

/*

String.format("%.2f", BMI)

Lấy giá trị BMI (ví dụ: 22.857142...)
Định dạng lại thành chuỗi chỉ giữ 2 chữ số thập phân
Trả về chuỗi "22.86" (có làm tròn tự động)


*/