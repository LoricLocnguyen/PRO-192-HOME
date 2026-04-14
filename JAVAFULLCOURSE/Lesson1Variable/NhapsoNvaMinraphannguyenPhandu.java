import java.util.Scanner ;


public class NhapsoNvaMinraphannguyenPhandu {
    public static void main(String[] args ){
        int a , b;
        Scanner  sc = new Scanner(System.in);
        System.out.print("Nhap 2 so a va b : " );
        a = sc.nextInt();
        b = sc.nextInt();
        int phanNguyen = a/b;
        int phanDu = a%b;
        System.out.print("Phan nguyen giua a và b la " + phanNguyen +  " Phan du la : " + phanDu );
    }
}
