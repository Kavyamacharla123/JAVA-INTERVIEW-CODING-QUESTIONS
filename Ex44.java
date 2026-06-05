public class Ex44 {
    public static int natNum(int n){
        if(n==1){
            return 1;
        }
        else{
            return n+natNum(n-1);
        }
    }
    public static void main(String[] args) {
        System.out.println(natNum(5));
    }
}
