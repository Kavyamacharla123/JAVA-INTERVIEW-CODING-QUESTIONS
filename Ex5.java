
import java.util.ArrayList;



public class Ex5 {
    public static void main(String[] args) {
       int Gsum=0,Bsum=0;
        int[] marks={14,3,31,67,32,75};
        ArrayList<Integer> girl=new ArrayList<Integer>();
        ArrayList<Integer> boy=new ArrayList<Integer>();

        for(int ele:marks){
            if(ele%2==0){
                girl.add(ele);
                Gsum+=ele;
            }
           else{
            boy.add(ele);
              Bsum+=ele;
           }
            }
            System.out.print("Girls Sum:"+Gsum);
            System.out.print("Boys:"+Bsum);


           // int[] marks={14,23,31,67,32,75};
            /*Scanner sc=new Scanner(System.in);
            char gender=sc.next.charAt(0);*/
            //char gender='b';
          // int sum=0;
           /*if(gender=='g') 
           {
            for(int i=0;i<marks.length;i+=2)
            {
                sum+=marks[i];
            }
           }
           else{
            for(int i=1;i<marks.length;i+=2)
            {
                sum+=marks[i];
            }
           }
        System.err.println(sum); */
        }
}
