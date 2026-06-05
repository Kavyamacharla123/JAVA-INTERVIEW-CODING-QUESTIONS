//Used to find the missing element in array
public class Ex22 {
    public static void main(String[] args) {
        int[] arr={7,4,1,3,5,6};
        int max=arr[0];
        for(int i=1;i<arr.length;i++){
             if(arr[i]>max){                                                                                                                                                             
                max=arr[i];
             }
        }
        int num=max*(max+1)/2;
        int sum=0;
        for(int ele:arr) {
            sum+=ele;
        }
System.out.println("Missing Element:"+(num-sum));
        }
}
