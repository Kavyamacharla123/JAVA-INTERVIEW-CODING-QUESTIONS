
import java.util.HashMap;
import java.util.Scanner;

public class CollectionEx4 {
    public static void main(String[] args) {
        HashMap<String,Integer> menu=new HashMap<String,Integer>();
        menu.put("biryani", 450);
        menu.put("starters", 500);
        menu.put("butter-chicken", 399);
        menu.put("juicy mandi", 450);
        Scanner sc=new Scanner(System.in);
        //String item=sc.nextLine();
        //System.out.println("Tell your choice");
        String choice="yes";
        int total=0;

          while(choice.equals("yes")){ 
            System.out.println("enter food item to order?");
            String item=sc.next();
            //System.out.println(item);
            if(menu.containsKey(item)){
              total+=menu.get(item);    
            }
            else{
              System.out.println(item+" Not Available");
            }
            System.out.println("wants to order more food (yes/no): ");
            choice=sc.next();
            //System.out.println(choice);
          }
        //System.out.println(menu.containsKey("juicy mandi"));
        System.out.println(total+(total*10)/100);
    }
}
