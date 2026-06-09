import java.util.TreeSet;

public class SetEx {
    public static void main(String[] args) {
        //HashSet<Integer> hs=new HashSet<Integer>();
        TreeSet<Integer> hs=new TreeSet<Integer>();
        hs.add(10);
         hs.add(30);
        hs.add(20);
       
        hs.add(40);
        hs.add(40);//duplicate data dosent displayed again and again
        hs.add(50);
        hs.remove(50);
       // hs.clear();
       //hs.removeAll(hs);
       System.out.println(hs.contains(50));
        System.out.println(hs.size());
        System.out.println(hs);
        //System.out.println();

    }
}
