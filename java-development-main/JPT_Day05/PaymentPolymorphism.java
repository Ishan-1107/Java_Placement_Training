package JPT_Day05;

public class PaymentPolymorphism {
    public static void main(String arg[]){
        Payment payment;
        payment = new CardPayment();
        payment.pay(1500);

         payment = new UpiPayment();
        payment.pay(500);
    }
}

class Payment {
    void pay(double amount){
        System.out.println("Generic payment: "+ amount);
    }
}

class CardPayment extends Payment{
    @Override 
    void pay(double amount){
        System.out.println("paid by card: "+ amount);
    }
}

class UpiPayment extends Payment{
    @Override
    void pay(double amount){
        System.out.println("paid by upi: "+ amount);
    }
}

