//Program to seperate even numbers and odd numbers from one list
import java.util.ArrayList;

public class Ex4 {
    public static void main(String[] args) {
        int[] arr={4,13,7,18,22,39,89,56};
        ArrayList<Integer> odd_List=new ArrayList<Integer>();
        ArrayList<Integer> even_List=new ArrayList<Integer>();
        for(int ele:arr){
            if(ele%2==0){
                even_List.add(ele);
            }
            else{
                odd_List.add(ele);
            }
        }
        System.err.println(even_List);
        System.err.println(odd_List);
    }
}
