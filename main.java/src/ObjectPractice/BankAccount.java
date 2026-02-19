package ObjectPractice;

public class BankAccount {
    private double balance;

    public BankAccount( double initialBalance) {
        balance = initialBalance;
    }

    public void deposit(double  amount){
        if (amount > 0) {
            balance += amount;
        }
    }

    public void  withdraw(double  amount){
        if (amount > 0 && amount<= balance) {
            balance -= amount;
        }
        else System.out.println("Insufficient Balance ");
        
    }
     public double  getBalance(){
            return balance;
        }
        public class Main{
            public static void main(String[] args) {
                BankAccount acc = new  BankAccount(1000);
                acc.withdraw(5000);
                acc.deposit(300);
                System.out.println("Balance= "+acc.getBalance());
            }
        }
}
