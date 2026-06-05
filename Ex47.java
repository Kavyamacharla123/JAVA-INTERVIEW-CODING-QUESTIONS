public class Ex47 {
    public static int sum(int n){
        int sum=0,rem;
        int temp=n;
        if(temp>0){
            rem=temp%10;
            sum+=rem;
            n=n/10;
        }
        return sum;
    }
    public static void main(String[] args) {
        System.out.println(sum(16831));
         System.out.println(sum(129));
    }
}
