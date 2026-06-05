
import java.util.Scanner;

public class Ex6 {
    public static void main(String[] args) {
       // int a=5,b=4;
        Scanner sc=new Scanner(System.in);
        char op=sc.next().charAt(0);
        int a=sc.nextInt();
        int b=sc.nextInt();
        if(op=='+'){
            System.out.println(a+b);
        }
        else if(op=='-'){
            System.out.println(a-b);
        }
        else if(op=='*'){
            System.out.println(a*b);
        }
        else if(op=='/'){
            if(b!=0){
             System.out.println(a/b);
            }
        else{
            try{
                System.out.println(a/b);
                
            }
           catch(ArithmeticException ae){
            System.out.println(ae);
           }
        }
        }
        else if(op=='%'){
            System.out.println(a%b);
        }
        else{
            System.out.println("Invalid Input");
        }
    }
}
