public class Doinhiphanthanhthapphan {
    public static void main(String[] args) {
        String binaryString ="11001010";

        try{
            int decimal = Integer.parseInt(binaryString,2);

            System.out.println("Chuoi nhi phan : " + binaryString);
            System.out.println("Gia tri thap phan tuong ung : " + decimal );
        }catch (NumberFormatException e) {
            System.out.println("Loi: Chuoi nhap vao khong phai la dinh dang nhi phan hop le  ");
        }
        }
    }
    

