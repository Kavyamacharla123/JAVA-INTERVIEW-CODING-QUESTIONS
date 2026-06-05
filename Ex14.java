import java.util.Scanner;
public class Ex14 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        /*for (int i = 1; i <= 10; i++) {
            int res=n*i;
            System.out.println(n +"*" +i +"="+ res);
        }*/
       for(int i=1;i<=n;i++){
         for (int j = 1; j <=i; j++) {
             System.out.print('*');
         }
         System.out.println();
        }
        
        for(int i=n;i>=1;i--){
         for (int j = i; j >=1; j--) {
             System.out.print('*');
         }
         System.out.println();
        }
        
       }
        //System.out.println(res);
    }

