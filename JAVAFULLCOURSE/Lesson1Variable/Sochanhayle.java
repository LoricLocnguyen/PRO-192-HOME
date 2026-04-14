
import java.util.Scanner;

public class Sochanhayle {
    public static void main(String[]args ){
        int n;
        Scanner sc = new Scanner(System.in);
        int songuyen = sc.nextInt();
        if(songuyen % 2==0){
            System.out.println("La so chan");
        }else{
            System.out.println("La so le ");
        }
    }
    
}
