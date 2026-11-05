
/**
 * Write a description of class BankDriver here.
 *
 * @Neel G.
 * @11/5/26 
   */
public class BankDriver
{
    public static void main(String[] args) {
        // create BankAccount objects using constructors
        BankAccount acc1 = new BankAccount("Neel Gulati", 10000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000.01);
        BankAccount acc2 = new BankAccount(); // uses the default contructor
        
        
        
        if (acc1.withdraw(250.00) == true) 
            System.out.println("Money widthdrawn successfully. You have $" + acc1.getBalance() + " left in the account.");
        else
            System.out.println("Money Unsuccessfully widthdrawn = LOSER BROKIE!!!!");
            
        if (acc2.withdraw(250.00)) 
            System.out.println("Money widthdrawn successfully. You have $" + acc1.getBalance() + " left in the account.");
        else
            System.out.println("Money Unsuccessfully widthdrawn = LOSER BROKIE!!!!");
            
            
        acc1.applyInterest(100000009000000000.11, 12);
        
        System.out.println(acc1);   
        System.out.println(acc2);
    
    }
}
