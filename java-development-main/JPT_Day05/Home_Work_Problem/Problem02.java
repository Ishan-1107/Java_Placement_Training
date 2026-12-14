//Problem statement: Create a BankAccount class with account number, holder name and private balance. 
// Initialize it using a constructor. Implement deposit, withdrawal and balance display. 
// Reject non-positive transactions and prevent withdrawal when funds are insufficient.

package JPT_Day05.Home_Work_Problem;

class BankAccount {
    private int accountNo;
    private String holderName;
    private double balance;

    BankAccount(int no, String name, double openingBalance){
        accountNo = no;
        holderName = name;
        balance = openingBalance;
    }

    void deposit(double amount){
        if(amount>0){
            balance += amount;
        }
        else{
            System.out.println("Invalid Amount");
        }
    }

    void withdrawal(double amount){
        if (amount<=0) System.out.println("Invalid amount");        
        else if (amount<=balance) balance-=amount;       
        else System.out.println("Insufficient balance");
    }

    void display(){
       System.out.println("Account no.:"+ accountNo+ "\n "+ "Name: "+holderName+"\n"+" Balance: "+ balance);
    }
}

public class Problem02 {
    public static void main(String arg[]){
        BankAccount ba = new BankAccount(100, "Shubham", 15000.0);
        
        ba.deposit(1500.0);
        ba.withdrawal(1200.0);
        ba.display();
    }
}
