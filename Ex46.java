//Used to count no. of stars in string
public class Ex46 {
    public static void main(String[] args) {
        String s="b*isc*ll*ge";
        char[] ch=s.toCharArray();
        int count=0;
        for(char c:ch){
            if(c=='*'){
                count++;
            }
        }
        System.out.println("No. of * are: "+count);
        //System.out.println(ch);
    }
}
