public class Overflowbyte {
    public static void main(String[]args){
        byte a = (byte) 128;
        System.out.println(a);
        byte b = (byte)200;
        System.out.println(b);
    }
    
}


//GIẢI THÍCH VÌ SAO LẠI IN KẾT QUẢ NHƯ NÀY 
// BỞI VÌ KIỂU BYTE CHỈ NHẬN 256 GIÁ TRỊ( TỪ -128-->127)
// MÀ GIÁ TRỊ BYTE128 LẠI HƠN 127 ==> giá trị Byte = Giá trị gốc mod 256
// ==> 128-256 = -128
// 200-256= -56;