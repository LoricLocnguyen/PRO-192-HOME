public class epkieutusoNguyenraDouble {
    public static void main(String[] args ){
        int a = 7;
        int b = 2;
      int ketqua = a/b;
      double ketquakhiepkieu = ketqua;  // khác với c thì java có thể ép kiểu từ int --> double bằng cách khai báo biến int xong khai báo biến double cho biến double = biến int ( đơn giản )
      System.out.print("Ket qua giua a va b la : " +ketquakhiepkieu);
    }
    
}
