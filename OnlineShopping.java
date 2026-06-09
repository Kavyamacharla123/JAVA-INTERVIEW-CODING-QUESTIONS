
import java.util.*;

public class OnlineShopping {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String newItem=sc.next();
        List<String> products=new ArrayList<String>();
        products.add("laptop");
        products.add("cooler");
        products.add("WallStickers");
        products.add("AC");
       
        // List products1=new ArrayList();

        // //ArrayList products1=new ArrayList<>();
        // products1.add("mobile");
        // products1.add(123);
        // System.out.println(products1);
        boolean isthere=false;
         for(String ele:products){
            if(ele.equals(newItem)){
                isthere=true;
                break;
                
            }
        }
            if(isthere==true){
              System.out.println("Item is already existed");
            }
            else{
                //isthere=false;
                 products.add(newItem);
                 System.out.println("Item added successfully");
            }
            // if(products.contains(newItem)){
            //     System.out.println("Item is already existed");
            // }
            // else{
            //     products.add(newItem);
            //     System.out.println("Item added successfully");
            //     System.out.println(products);
            // }
         
        System.out.println(products);
        //for iterating the elements
        // for(String ele:products){
        // System.out.println(ele);
        // }
        //products.remove(0);//by index
        //products.remove("AC");//by value
        // System.out.println(products.size());
        // System.out.println(products.isEmpty());
    }
}
