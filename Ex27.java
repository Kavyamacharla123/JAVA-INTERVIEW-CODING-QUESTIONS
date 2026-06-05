public class Ex27 {
    public static void main(String[] args) {
        String name="bItscollege"; //string literal
        //String name=new String("kavya");//string object
        //System.out.println(name.charAt(3));
        //System.out.println(name.length());
    //    for (int i = name.length()-1; i >=0; i--) {
    //        System.out.print(name.charAt(i)+ " ");

    //    }
            int c=0;
              for (int i = 0; i < name.length(); i++) {
                  if(name.charAt(i)=='a'||name.charAt(i)=='e'||name.charAt(i)=='i'||name.charAt(i)=='o'||name.charAt(i)=='u'||name.charAt(i)=='A'||name.charAt(i)=='E'||name.charAt(i)=='I'||name.charAt(i)=='O'||name.charAt(i)=='U'){
                    c++;
                    System.out.println(name.charAt(i)+ " ");
                  }
                  
              }
              System.out.println(c);

    }
}
