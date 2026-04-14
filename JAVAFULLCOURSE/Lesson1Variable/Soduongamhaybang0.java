import java.util.Scanner;

public class Soduongamhaybang0 {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        float realnumber = sc.nextInt();
        if(realnumber>0){
           System.out.println("So duong ");

        }else if(realnumber <0){
            System.out.println("So am ");
        }else{
            System.out.println("La so 0 ");
        }
        
    }
    
}
