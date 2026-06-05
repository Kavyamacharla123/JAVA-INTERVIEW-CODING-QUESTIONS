public class Ex1 {
    public static void main(String[] args) {
        int[] alice={1,2,7};
        int[] bob={9,2,3};
       /* int len=alice.length;
        System.out.println(alice[len-1]);*/
        int acount=0,bcount=0;
        for(int i=0;i<alice.length;i++){
            if(alice[i]>bob[i]){
                acount++;
            }
            else if(bob[i]>alice[i]){
                bcount++;
            }
            
        }
        System.out.println("alice points is:"+acount);
        System.out.println("bob points is:"+bcount);
    }
}
