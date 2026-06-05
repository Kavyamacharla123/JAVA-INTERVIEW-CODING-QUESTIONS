public class Ex23 {
    public static void main(String[] args) {
        int arr[]={54,93,12,65};
        //int temp;
        for (int ele: arr){
            int temp=ele;
             int sum=0;
            while(temp>0){
            int dig=temp%10;//4
            sum+=dig;//4
            temp=temp/10;
            }
            System.out.println(sum);
    }
}
}
