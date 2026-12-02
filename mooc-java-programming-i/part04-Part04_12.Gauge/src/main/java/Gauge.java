
public class Gauge {
 private int value;
 public Gauge(){
    this.value=0;
 }
    public static void main(String[] args) {
        // Test your Gauge class here

        Gauge g = new Gauge();
         while(!g.full()) {
             System.out.println("Not full! Value: " + g.value());
             g.increase();
         }
         System.out.println("Full! Value: " + g.value());
         g.decrease();
         System.out.println("Not full! Value: " + g.value());

    }

    public void increase(){
        if(this.value<5){
            this.value++;
        }
    }

    public void decrease(){
        if(this.value>0){
            this.value--;
        }
    }
    public int value(){
        return value;
    }
    public boolean full(){
        return value==5;
    }
}
