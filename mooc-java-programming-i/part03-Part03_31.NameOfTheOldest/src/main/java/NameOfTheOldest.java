
import java.util.Scanner;

public class NameOfTheOldest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int age=0;
        int oldestAge= 0;
        String name = "";
        String oldestName = "";
        
        while(true){
            String user_input = scanner.nextLine();
            if(user_input.equals("")){
                break;
            }
            
            String part[]= user_input.split(",");

            age = Integer.valueOf(part[1]);
            name = part[0];

           if(age>oldestAge){
            oldestAge= age;
            oldestName  = name;
           }
        }

        System.out.println("Name of the oldest: "+ oldestName);

    }
}
