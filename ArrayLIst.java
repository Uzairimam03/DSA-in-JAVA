import java.util.ArrayList;

public class ArrayLIst
{
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("Uzair");
        list.add("Saqlain");
        list.add("Hasnanin");
        list.add("Hasnain");
        // Checking the size of list
        list.size();
        // Set the value to Index 1 Ali
        list.set(3,"Ali");

        // Print the list
        System.out.println(list);

        // Print the size of list
        System.out.println("The size of list is : "+list.size());

    }
}
