
import java.util.Scanner;

public class Ex19 {
    public static void main(String[] args) {
        //int[] arr={10,4,5,6,2,3};
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();

        int[] arr=new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]=sc.nextInt();
            //System.out.println(arr[i]);
        }
        System.out.println("Elements are:");
        for (int i = 0; i < n; i++) {
            //arr[i]=sc.nextInt();
            System.out.println(arr[i]);
        } 
    }
}
