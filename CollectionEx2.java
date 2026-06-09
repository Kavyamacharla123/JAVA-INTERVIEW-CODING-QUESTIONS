
import java.util.Stack;

public class CollectionEx2 {
    public static void main(String[] args) {
        Stack<String> stack=new Stack<String>();
        stack.push("kavya");
        stack.push("rishi");
        stack.push("bittu");
        stack.push("chakkani");
        stack.push("chakkani");
        //stack.pop();
        // stack.pop();
        // stack.pop();
        // stack.pop();
        //stack.peek();
        //stack.clear();
        System.out.println(stack.capacity());
        stack.remove("chakkani");
        System.out.println(stack);
        System.out.println(stack.indexOf("apple"));
       // System.out.println(stack.contains("pavani"));
        //System.out.println(stack.peek());
       // System.out.println(stack.isEmpty());
        System.out.println(stack.size());
    }
}
