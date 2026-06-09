//finding first and second max
public class Ex20 {
    public static void main(String[] args) {
        int[] arr={4,6,12,89,45,34};
        //int max=arr[0];
        int fmax=Integer.MIN_VALUE;
        int smax=Integer.MIN_VALUE;
       // System.out.println(max);
       for(int ele:arr){
        if(ele>fmax){
        smax=fmax;
        fmax=ele;
        }
        else if(ele>smax&&ele!=fmax){
            smax=ele;
        }
 
       }
        // for(int i=1;i<arr.length;i++) {
        // //int i=0;
        // //For getting max element
        //     if(arr[i]>max){
        //       max=arr[i];
        //       //System.out.println(max);
        //     }  
        // //for getting minimum element
        // /*if(arr[i]<max){
        //       max=arr[i];
        //       //System.out.println(max);
        //     }  */
        // }
        //if(smax!=fmax){
        System.out.println(smax);
        //}
    }
}
