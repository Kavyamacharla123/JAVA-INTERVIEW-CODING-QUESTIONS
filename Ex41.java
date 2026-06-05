//Convertion of Binary to Decimal Number
import java.lang.*;
public class Ex41 {
    public static int binayToDecimal(int n){
       int rem;
       int sum=0,e=0;
       int val;
        while(n>0){ 
           rem=n%10;  
           val=rem*((int)Math.pow(2,e));
           sum+=val;
           e++;
           n=n/10;
          
        }
       return sum;
    }
    public static void main(String[] args) {
        System.out.println(binayToDecimal(0101));
    }
}
