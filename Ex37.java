public class Ex37 {
    static void Addition(int a,int b,int c){
        int res1=a+b+c;
        System.out.println(res1);
    }
    static void Multiply(int a,int b,int c){
        int res2=a*b*c;
        System.out.println(res2);
    }
    void Division(int a,int b){
        int res3=a/b;
        System.out.println(res3);
    }

    public static void main(String[] args) {
        Ex37 ex=new Ex37();
        Addition(2,3,4);
        Multiply(2, 3, 4);
        ex.Division(10,5);
    }
}
