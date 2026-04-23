import java.util.ArrayList;

public class BankManager<bankAccount> {

    private ArrayList<BankAccount> accounts = new ArrayList<>();

    public void createAccount(String name, int accNo, double balance) {
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber() == accNo) {
                System.out.println("Account Number Already exists!");
                return;
            }

            if (balance < 0) {
                System.out.println("Initial balance cannot be negative");
                return;
            }


        }
        BankAccount newAccount = new BankAccount(name, accNo, balance);

        accounts.add(newAccount);
        System.out.println("Account Created Successfully");


    }

    public BankAccount findAccount(int accNo) {

        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber() == accNo) ;
            return acc;
        }

        return null;

    }
}



