
import java.util.Scanner;

public class PersonalDetails {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String longestName = "";
        int count =0;
        int sumAge = 0;
        String name="";

        while(true){
            String input = scanner.nextLine();
            if(input.equals("")){
                break;
            }

            String[] parts =input.split(",");
            name= parts[0];
            int year = Integer.valueOf(parts[1]);

            if(name.length()>longestName.length()){
                longestName=name;
            }
            count++;
            sumAge =sumAge+year;
        }

        System.out.println("Longest name: "+longestName);
        System.out.println("Average of the birth years:"+(1.0*sumAge/count));
    }
}
