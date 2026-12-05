import java.util.Scanner;
public class Statistics {
    private int count;
    private int sum;

   
    public Statistics(){
        this.count = count;
        this.sum = sum;
   } 
   
        


    public void addNumber(int number) {
        // write code here
        this.sum = this.sum+number;
        this.count++;
    }

    public int getCount() {
        // write code here
        
        return this.count;
    }
    public int sum(){
        return this.sum;
    }
    public double average(){
        if(this.count!=0){
        return 1.0*this.sum/this.count;
        }else{
            return 0.0;
        }
    }
}

