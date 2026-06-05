
import java.util.Scanner;

public class Ex13 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int ch=sc.nextInt();
        switch(ch){
            default:
                System.err.println("Invalid Case");
            case 1:
                System.out.println("One");
                break;
            
            case 3:
                System.out.println("Three");
                break;
            case 2:
                System.out.println("Two");
                break;
            }
    }
}
