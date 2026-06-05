import java.util.*;
public class Ex35 {
    public static void main(String[] args) {
        String s1="matd";
         //String s2="atm";
         char[] ch1=s1.toCharArray();
         Arrays.sort(ch1);
         String res1=new String(ch1);

         String s2="atm";
        char[] ch2=s2.toCharArray();
         Arrays.sort(ch2);
         String res2=new String(ch2);
        if(res1.equals(res2)){
             System.out.print("Anagram");
         }
         else{
             System.out.print("Not Anagram");
         }
    //     int ch1;
    //     int ch2;
    //    for(int i=0;i<s1.length();i++){
    //     ch1=s1.charAt(i);
    //    }
    //    Arrays.sort(ch1);
    //     for(int i=0;i<s2.length();i++){
    //     ch2=s2.charAt(i);
    //    }




    }
}
