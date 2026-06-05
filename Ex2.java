public class Ex2 {
    public static void main(String[] args) {
        int a=5,b=23,s=7,t=17;
        int[] apple={5,6,-2,12};
        int[] orange={-9,-7,8,2};
        int acount=0,ocount=0;
        for(int i=0;i<apple.length;i++){
            if(a+apple[i]>=s && a+apple[i]<=t){
                acount++;
            }
        }
        for(int i=0;i<orange.length;i++){
            if(b+orange[i]>=s && b+orange[i]<=t){
                ocount++;
            }
        }

         System.out.println("Apples Count:"+acount);
         System.out.println("Oranges Count:"+ocount);
    }
}
