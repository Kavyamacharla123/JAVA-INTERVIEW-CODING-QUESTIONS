public class Ex39 {

    public static int evenArraySum(int nums[]){
        int sum=0;
        //int count=0;
        // for(int ele:nums){
        //     if(ele%2==0){
        //         //count++;
        //         sum+=ele;
        //     }
        // }

       for(int i=0;i<nums.length;i++){
          if(nums[i]%2!=0){
            sum+=nums[i];
          }
        }
        for(int i=0;i<nums.length;i++){
          if(nums[i]%2==0){
            sum+=nums[i];
          }
        }
        return sum;
    }
    public static void main(String[] args) {
        int[] nums={4,9,12,35,22,14};//4+12+22+14
        System.out.println("The Even sum is "+evenArraySum(nums));
    }
}
