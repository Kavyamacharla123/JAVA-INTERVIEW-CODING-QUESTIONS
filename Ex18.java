
import java.util.Scanner;

public class Ex18 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int count=0;
        int sum=0;
         int temp1=n;
        int temp=n;
       
        while(n>0){
             int rem=n%10;
            count++;
            n=n/10;
            //int res=rem*3*3;
        }
       // int sum=0;
        while(temp>0){
            int base=temp%10;
            sum+=Math.pow(base,count);
             temp=temp/10;
        }
        System.out.println(sum);
        if(sum==temp1){
            System.out.println("Armstrong");
        }
        else{
             System.out.println("Not Armstrong");
        }
    }
}
