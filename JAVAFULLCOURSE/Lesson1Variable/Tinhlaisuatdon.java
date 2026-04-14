
import java.util.Scanner;
public class Tinhlaisuatdon {
    public static void main(String[] args ) {
       Scanner sc = new Scanner(System.in);
       System.out.print("Nhap von ban co : ");
       double von = sc.nextDouble(); 
       System.out.print("Lai suat (%) nam : ");
       double laisuat = sc.nextDouble();
      System.out.print("So nam ban muon : ");
      double sonam = sc.nextDouble();
      double tienlai = von*laisuat/100*sonam;
      double tienlai2 = tienlai;
      double Tongtien = von + tienlai;
      System.out.println("Tien lai ma ban co la  : "+tienlai);
      System.out.println("Tong tien ma ban co ( bao gom tien lai + tien von ) : "+Tongtien);

     }
}
