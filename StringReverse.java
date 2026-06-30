// Java Program to Reverse a String using Stack
// importing the required packages
import java.io.*;
import java.util.*;
class StringReverse {
    // This method is used to reverse a string using stack
    public static String ReverseString(String str)
    {
        // creating an empty character array
        char[] reverseString = new char[str.length()];
        // Now defining a stack of character data type
        Stack<Character> stack = new Stack<Character>();

        // Traversing the String from starting to end and pushing the character of the string parallely using the push() method
        for (int i = 0; i < str.length(); i++) {
            // push the character into the Stack
            stack.push(str.charAt(i));
        }
        // The insertion is done

        // Now removing the character from the stack using pop() function till the stack becomes empty
        int i = 0;
        while (!stack.isEmpty()) { // While loop runs till the stack becomes empty
            reverseString[i++] = stack.pop();
        }
        // return string object
        return new String(reverseString);
    }

    // Driver code
    public static void main(String[] args)
    {
        
        // Creating an object to the Scanner class such that we can take the inputs from the user
        Scanner sc = new Scanner(System.in);
        System.out.println(" Enter a String: ");
        // reading the String
        String str = sc.next();
        // printing the string
        System.out.println(" The entered String is: " + str);
        // printing the reverse String
        System.out.println(" The String in reverse order is: " + ReverseString(str));
    }
}