
import java.util.Scanner;

public class EvenOdd {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if((n&1) == 0)
            System.out.println("Even Number");
        else
            System.out.println("It is Odd Number");
        /*int n=13;
        System.out.println((boolean)((n&1)==0)?"Even Num":"Odd NUm");*/
            
    }
}
