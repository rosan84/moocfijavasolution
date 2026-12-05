
import java.util.Scanner;

public class AverageOfPositiveNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double sum =0;
        int count = 0;

        while(true){
            int input = Integer.valueOf(scanner.nextLine());
            if (input > 0){
                count = count +1;
                sum = sum + input;
            }

            if(input == 0){
                if(count == 0){
                    System.out.println("Cannot calculate the average");
                    break;
                }else{
                    double avg = (sum/count);
                    System.out.println(avg);
                    break;
                }     
            }
        }
    }
}
