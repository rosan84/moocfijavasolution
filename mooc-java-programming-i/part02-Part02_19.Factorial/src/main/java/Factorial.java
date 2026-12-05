
import java.util.Scanner;

public class Factorial {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Give a number: ");
        int n = Integer.valueOf(scanner.nextLine());
        int fact=1;
        int i =1;
        while(i<=n){
            fact = fact*i;
            i++;
        }
        System.out.println("Factorial: "+ fact);
    }
}
