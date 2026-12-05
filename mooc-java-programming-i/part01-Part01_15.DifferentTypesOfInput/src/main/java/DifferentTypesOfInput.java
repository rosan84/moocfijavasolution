
import java.util.Scanner;

public class DifferentTypesOfInput {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Write your program here
        System.out.println("Give a string:");
        String answer= scanner.nextLine();
        System.out.println("Give an integer:");
        int number= Integer.valueOf(scanner.nextLine());
        System.out.println("Give a double:");
        double floatingpoint= Double.valueOf(scanner.nextLine());
        System.out.println("Give a boolean:");
        boolean true_false= Boolean.valueOf(scanner.nextLine());

        System.out.println("You gave the string "+ answer);
        System.out.println("You gave the integer "+ number);
        System.out.println("You gave the double "+ floatingpoint);
        System.out.println("You gave the boolean "+ true_false);

    }
}
