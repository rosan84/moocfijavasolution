public class MainProgram {
        public static void main(String[] args) {
        // Scanner scanner = new Scanner(System.in);
        
        // Here you can write code to test that PaymentCard works as intended
        // be sure to erase the extra code for the last part of the exercise!
        PaymentCard PaulCard = new PaymentCard(20);
        PaymentCard MattCard =new PaymentCard(30);
        PaymentCard card = new PaymentCard(100);
        
        
        PaulCard.eatHeartily();
        System.out.println("Paul: "+PaulCard);

        MattCard.eatAffordably();
        System.out.println("Matt: "+ MattCard);

        PaulCard.addMoney(20);
        System.out.println("Paul: "+PaulCard);

        MattCard.eatHeartily();
        System.out.println("Matt: "+ MattCard);

        PaulCard.eatAffordably();
        PaulCard.eatAffordably();
        System.out.println("Paul: "+PaulCard);


        MattCard.addMoney(50);
        System.out.println("Matt: "+MattCard);
    }

}
