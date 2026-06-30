import java.util.Scanner;

public class Search {

        public static void main(String[] args) {

            int[] num = {1, 2, 3, 4, 5};
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter a number to check");
            int toFind = sc.nextInt();
            boolean found = false;

            for (int n=0; n<5; n++) {
                if (n == toFind) {
                    found = true;
                    break;
                }
            }

            if(found)
                System.out.println(toFind + " is found.");
            else
                System.out.println(toFind + " is not found.");
        }
    }


