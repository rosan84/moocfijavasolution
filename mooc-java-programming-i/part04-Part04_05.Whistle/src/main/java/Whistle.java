
public class Whistle {
    private String whistle;
    public Whistle(String whistleSound){
        this.whistle=whistleSound;
    }
    public static void main(String[] args) {
        Whistle duckWhistle = new Whistle("Kvaak");
        Whistle roosterWhistle = new Whistle("Peef");
        duckWhistle.sound();
        roosterWhistle.sound();
        duckWhistle.sound();
    }
    public void sound(){
        System.out.println(this.whistle);
    }
}
