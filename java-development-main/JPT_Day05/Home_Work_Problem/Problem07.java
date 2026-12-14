//Problem statement: Create abstract Payment with amount and abstract makePayment(). Implement CreditCardPayment, UPIPayment and CashPayment, each with its own payment behavior.

package JPT_Day05.Home_Work_Problem;

abstract class Payment {    
    double amount;   
    Payment(double amount) {
        this.amount=amount;
        }    
        abstract void makePayment(); 
    } 
class CreditCardPayment extends Payment {   
    CreditCardPayment(double a) {
        super(a);
    }    
    void makePayment() { 
        System.out.println("Card payment: "+amount); 
    } 
} 

class UPIPayment extends Payment {    
    UPIPayment(double a) { 
        super(a); 
    }    
    void makePayment() { 
        System.out.println("UPI payment: "+amount); 
    } 
} 
class CashPayment extends Payment {    
    CashPayment(double a) 
    { super(a); 

    }    
    void makePayment() { 
        System.out.println("Cash payment: "+amount); 
    } 
}
public class Problem07 {
    public static void main(String arg[]) {
        Payment p1 = new CreditCardPayment(100.0);
        Payment p2 = new UPIPayment(200.0);
        Payment p3 = new CashPayment(300.0);

        p1.makePayment();
        p2.makePayment();
        p3.makePayment();
    }
}
