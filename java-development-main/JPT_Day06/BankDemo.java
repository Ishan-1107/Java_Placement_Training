package JPT_Day06;

class InsufficientBalanceException extends java.lang.Exception{
    public InsufficientBalanceException(String message){
        super(message);
    }
}

class BankAccount {
    private double balance = 5000;

    public void withdraw(double amount) throws InsufficientBalanceException{
        if(amount <= 0){
            throw new IllegalArgumentException("Amount IllegalArgumentException");
        }

        if(amount > balance){
            throw new InsufficientBalanceException("Insufficient balance Avaliable: "+ balance);
        }
        balance-= amount;
        System.out.println("Widthdrawal successful. balance: "+ balance);
    }
}

public class BankDemo {
    public static void main(String arg[]){
        BankAccount account = new BankAccount();
        try{
            account.withdraw(6000);

        }catch (InsufficientBalanceException e){
            System.out.println(e.getMessage());
        }
    }
}
