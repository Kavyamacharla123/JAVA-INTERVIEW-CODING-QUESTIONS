public class Ex30 {
    public static void main(String[] args) {
        String s="a123";
        String s1="mango";
        System.out.println(s.isEmpty());//false
        //System.out.println(s.indexOf('z'));
        System.out.println(s1.contains("go"));
        System.out.println(s1.startsWith("man"));
        System.out.println(s1.endsWith("om"));
        //System.out.println(s.substring(2));
     







        String s2="Bitss8924";
        int ucount=0;
        int lcount=0;
        int dcount=0;
        int scount=0;
        char[] chr=s2.toCharArray();
        if(s2.length()>=8){
        /*for (char c:chr) {
            if(c>='A' && c<='Z'){
                   ucount++;
               // System.out.println("It is a Strong password");
            }
            else if(c>='a' && c<='z'){
                   lcount++;
               // System.out.println("It is a Strong password");
            }
            else if(c>='0' && c<='9'){
                   dcount++;
               // System.out.println("It is a Strong password");
            }
             else {
                scount++;
             }   
             
        }*/

        for(int i=0;i<s2.length();i++){
        if(s2.charAt(i)>='A' && s2.charAt(i)<='Z'){
            ucount++;
        }
        else if(s2.charAt(i)>='a' && s2.charAt(i)<='z'){
            lcount++;
        }
        else if(s2.charAt(i)>='0' && s2.charAt(i)<='9'){
            dcount++;
        }
        else{
            scount++;
        }

       }
        }
            if(s2.length()>8&&ucount>0 && lcount>0 &&dcount>0&&scount>0){
                System.out.println("It is a valid password");
             }
            else{
                System.out.println("It is a Invalid password");
            }
    
        // else{
        //     System.out.println("It is a weak password");
        // }
        
    }
}
