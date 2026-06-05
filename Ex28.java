public class Ex28 {
    public static void main(String[] args) {
        String s="malayalam";
        String rev="";
        int len=s.length()-1;
        for (int i = len; i >=0; i--) {
           //System.out.print(s.charAt(i)+ " ");
             rev+=s.charAt(i);
        }
       if(rev.equals(s)){
               System.out.println("palindrome");
       }
       else{
        System.out.println("Not palindrome");
       } 
    }
}
