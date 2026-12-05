
import java.util.Scanner;

public class SimpleCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Write your program here
        System.out.println("Give the first number:");
        Integer first = Integer.valueOf(scanner.nextLine());
        System.out.println("Give the second number:");
        Integer second = Integer.valueOf(scanner.nextLine());
        Integer sum = first + second;
        Integer sub = first - second; 
        Integer mul = first * second; 
        double div = (double)first/ second;
        System.out.println(first + " + " + second +" = " +sum); 
        System.out.println(first + " - " + second +" = " +sub); 
        System.out.println(first + " * " + second +" = " +mul); 
        System.out.println(first + " / " + second +" = " +div); 



    }
}
