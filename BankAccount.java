public class BankAccount {

    private final String name;
    private final int accountNumber;
    private double balance;

    public double getBalance() {
        return balance;
    }

    public String getName() {
        return name;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    BankAccount(String name, int accountNumber, double balance){
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.name = name;
    }

    public void deposit(double amount) {
        if (amount >= 0) {
            balance += amount;
            System.out.println("Deposit Successful. New Balance: $" + balance);
        } else {
            System.out.println("Invalid amount!");

        }
    }
    public void withdraw(double amount){
        if (amount<0){
            System.out.println("Invalid amount");
        } else if (amount>balance) {
            System.out.println("insufficient balance");
        } else {
            balance-= amount;
            System.out.println("Withdrawal successful. New Balance: $" + balance);
        }

    }
    public void displayDetails(){
        System.out.println("Account Holder:" + name);
        System.out.println("Account Number:" + accountNumber);
        System.out.println("Balance: $" + balance);
    }


}
