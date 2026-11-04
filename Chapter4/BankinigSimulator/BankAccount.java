
/**
 * Write a description of class BankingSim here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
// class header
public class BankAccount
{
    // instance variables - replace the example below with your own
   private String accountHolder;
   private double balance;
   private int transactionCount;
   
   // constant definition
   private static final double MIN_BALANCE = 0.0;
   
   // default constructor
   public BankAccount() {
       // this refers to the current instance of the class (object)
       this.accountHolder = "Unnamed";
       this.balance = 0.0;
       this.transactionCount = 0;
   }
   // overloaded constructor with parameters
   public BankAccount(String accountHolder, double initialBalance) {
       this.accountHolder = accountHolder;
       if (initialBalance >= BankAccount.MIN_BALANCE)
           this.balance = initialBalance;
       else
           this.balance = BankAccount.MIN_BALANCE; 
       this.transactionCount = 0;
    }
    // withdrawn the given amount
    public boolean withdrawAmount(double amount) {
           if (balance >= amount) {
               balance -= amount;
               transactionCount++;
               return true;
           }
           else
               return false;
       }
}
