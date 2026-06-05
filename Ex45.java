public class Ex45 {
    public static void towerOfHanoi(int n,char s,char d,char aux){
        if(n==0){
            return;
        }
        else{
             towerOfHanoi(n-1, s, aux,d);
             System.out.println("Disk " +n+ " transfer from source "+s+" to "+d);
              towerOfHanoi(n-1, d, aux, s);
        }


    }
    public static void main(String[] args) {
        towerOfHanoi(3, 'A', 'B', 'C');
    }
}
