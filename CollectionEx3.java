
import java.util.LinkedList;

public class CollectionEx3 {
    public static void main(String[] args) {
        LinkedList<Integer> lis=new LinkedList<Integer>();
        lis.add(30);
        lis.add(40);
        lis.add(50);
        lis.addFirst(100);
        lis.addLast(200);
        lis.add(1, 20);
        // lis.removeFirst();
        // lis.removeLast();
        // lis.remove(0);
        // lis.remove();
        // lis.clear();
        lis.clone();
        //Displaying and iterating elements using for each loop
        // for(int ele:lis){
        //     System.out.println(ele);
        // }
         //Displaying and iterating elements using for  loop
        for(int i=lis.size()-1;i>=0;i--){
            System.out.println(lis.get(i));
        }
        System.out.println(lis);
        //System.out.println(lis.contains(0));
        System.out.println(lis.size());
       
    }
}
