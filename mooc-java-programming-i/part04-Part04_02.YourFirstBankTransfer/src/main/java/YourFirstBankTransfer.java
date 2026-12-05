
public class YourFirstBankTransfer {

    public static void main(String[] args) {
        // Do not touch the code in Account.java
        // write your program here
        Account MatthewAccount = new Account("Matthews account", 1000);
        Account Myaccount = new Account("My account", 0);

        MatthewAccount.withdrawal(100);
        Myaccount.deposit(100);

        System.out.println(MatthewAccount);
        System.out.println(Myaccount);

        
    }
}
