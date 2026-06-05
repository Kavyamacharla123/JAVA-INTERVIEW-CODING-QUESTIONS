import java.util.Scanner;

public class Ex11 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String temp=sc.next();
         System.out.println("Temp ?");
        if(temp.equals("high")){
            System.out.println("Unable to play");
        }
        else if(temp.equals("medium")){
            boolean cloudy=sc.nextBoolean();
             System.out.println("Cloudy");
            if(cloudy==true || cloudy==false){
               System.out.println("Able to play a sport");
            }
        }

        else{
            boolean rainy=sc.nextBoolean();
            System.out.println("Rainy");
            if(rainy==true){
                System.out.println("Unable to play");
            }
            else{
                System.err.println("Able to play");
            }
        }
    }
}
