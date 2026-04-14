public class Variable {
    public static void main(String[] args) {
        //Interger --> byte , short ,int , Long 
        // Binary(2), Octal(8) , Decimail(10) , Hexadecimal(16)
        //byte b = 5;
        byte b = 05; // Octal representation of 5
        byte b2 = 0xB; // Hexadecimal representaion of 6 --> 0-9 : 0-1-2-3-4-5-6-7-8-9 , A-F : 10-11-12-13-14-15
        byte b3 = 0b110; // Binary representaion of 6
        short s = 10;
        int i = 4000;
        long l = 10000;
     
      // Real number --> float , double
         float f = 10.54f;  //single precision --> 6-7 digits
         double d = 23.0987; // double precision --> 15-16 digits

      // chracter --> char
         char c = 'a';

      //bolean --> boolean
         boolean bool = true;
        System.out.println("Integer values -->" + b + ", " + b2 + ", " + b3 + ", " + s + " , " + i + " , " + l);
        System.out.println("Real number values -->" + f + " , " + d);
        System.out.println("Character value -->" + c );
        System.out.println("Boolean value -->" + bool);

    }
}