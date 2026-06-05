//REversing of Array elements without changing order
public class Ex40 {
    public static void revOfArray(int arr[]){
          for(int ele:arr){
            int rev=0;
            int rem;
            int temp=ele;
            while(temp>0){
             rem=temp%10;
             rev=rev*10+rem;
             //count++;
             temp=temp/10;
          }
          System.out.print(rev+ " ");
        }
         System.err.println();
    }
    public static void main(String[] args) {
        int[] arr={134,674,454,901};//431 476 454 109
        revOfArray(arr);
    }
}
