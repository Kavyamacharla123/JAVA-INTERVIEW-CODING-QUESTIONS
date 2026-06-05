public class BitwiseEx {
    public static void main(String[] args) {
        // int a=3,b=7;
       // System.out.println(a&b);
         //System.out.println(a|b);
        //    System.out.println(a^b);
        // boolean b=true;
        // System.out.println(b);
        int a=5,b=7;
        System.out.println("Before Swap a is:" +a+ "and b is :"+b);
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("After Swap a is:" +a+ "and b is :"+b);
        

    }
}
