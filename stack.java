import java.util.Stack;

public class stack {

    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        // Add the integers  in stack
        stack.add(10);
        stack.add(20);
        stack.add(30);
        System.out.println(stack);
        // pop (remove) the element from top and add it to the variable top and print it
        var top = stack.pop();
        System.out.println(top);
        System.out.println(stack);
        // peek the element and store it in top
        top = stack.peek();
        System.out.println(top);
        System.out.println(stack);



    }

}
