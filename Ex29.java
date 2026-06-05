public class Ex29 {
    public static void main(String[] args) {
        //in creation of string literal
        String s="hello";
        String s2="hello";
        System.out.println(s==s2);//true
        System.out.println(s.equals(s2));//true


        //in creation of string object
        String s3=new String("hello");
        String s4=new String("hello");
         System.out.println(s3==s4);//checks addresses//false
        System.out.println(s3.equals(s4));//checks data//true

        //toCharArray() used for converting  string to chararray 
        char[] charac=s.toCharArray();
        for(char ch:charac){
         System.out.print(ch+ " ");
        }

        //valueOf() used for converting chararray to string
        char[] c1={'a','b','c'};
        String s1=String.valueOf(c1);
        System.out.println(s1);


        System.out.println();
        System.out.println(s.toUpperCase());
        int c=0;
        for(int i=0;i<s.length()-1;i++){
            c++;
        }
        System.out.println(c);//counting no. of digits in string
    } 
}
