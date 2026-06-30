

public class Reversing_Array {

    public static void main(String[] args) {
        // Reversing a string in array
        String orgStr = "Uzair";
        StringBuilder reverseStr = new StringBuilder();
        System.out.println("Orignal String =" +orgStr);

        for (int i = 0; i < orgStr.length(); i++) {
            reverseStr.insert(0, orgStr.charAt(i));
        }
        System.out.println("Reversed String =" +reverseStr);
    }
}
