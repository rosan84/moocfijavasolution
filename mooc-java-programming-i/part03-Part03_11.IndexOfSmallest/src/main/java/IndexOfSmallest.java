
import java.util.ArrayList;
import java.util.Scanner;

public class IndexOfSmallest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // implement here a program that reads user input
        // until the user enters 9999
        
        // after that, the program prints the smallest number
        // and its index -- the smallest number
        // might appear multiple times
       
       ArrayList<Integer> list= new ArrayList<>();
       while(true){
        int input = Integer.valueOf(scanner.nextLine());
        if(input == 9999){
            break;
        }

        list.add(input);
       }

       
        //let smallest number be the first one
        int smallest = list.get(0);
        int i =0;
        while(i<list.size()){
            int number =list.get(i);
            if(number<smallest){
                smallest=number;
            }
            i++;
        }

        System.out.println("Smallest number: "+smallest);
        
        for(int index =0;index<list.size();index++){
            if(smallest==list.get(index)){
            System.out.println("Found at index: "+index);
           }
        }  
    }
}
