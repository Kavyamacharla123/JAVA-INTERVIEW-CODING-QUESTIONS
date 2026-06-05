//ATM Work Flow with nestedif
import java.util.Scanner;
public class Ex12 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        float cgpa=sc.nextFloat();
        int back=sc.nextInt();
        int coding=sc.nextInt();
        int comm=sc.nextInt();
        if(cgpa>=7.5f){
            if(back<=2){
                if(coding>=2){
                    if(comm>=60){
                       System.out.println("Eligible for placements");
                    }
                    else{
                        System.out.println("Improve your com skills");
                    }
                }
                else{
                    System.out.println("Improve coding skills");
                }
            }
            else{
                System.out.println("sorry,atmost 2 backlogs accepted");
            }
        }
        else{
            System.out.println("NOt qualified");
        }
    }
}
