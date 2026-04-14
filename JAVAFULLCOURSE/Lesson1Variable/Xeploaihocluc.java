import java.util.Scanner;

public class Xeploaihocluc {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        double diem =sc.nextDouble();
        if(diem>=8){
            System.out.println("Xep loai gioi ");
        }else if(diem>=6.5){
            System.out.println("Xep loai kha");
        }else if(diem>=5){
             System.out.println("Xep loai trung binh ");

        }else{
            System.out.println("Xep loai yeu");
        }
        
        }
}
