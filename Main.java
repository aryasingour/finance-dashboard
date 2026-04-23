import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        BankAccount acc = new BankAccount("Arya", 101, 5000);

        acc.displayDetails();
        acc.withdraw(2000);
        acc.deposit(3000);

         BankManager manager = new BankManager();


         manager.createAccount("Arya",101,5000);
         manager.createAccount("chinu",102,6000);
         manager.createAccount("chintu",103,7000);

         BankAccount foundAcc = manager.findAccount(101);

         if(foundAcc!=null){
             foundAcc.displayDetails();
         }else {
             System.out.println("Account not found!");
         }

         Scanner sc = new Scanner(System.in);

       BankManager manager = new BankManager();
       while(true){
           System.out.println("\n==== BANK MENU ====");
           System.out.println("Create Account");
           System.out.println("Deposit");
           System.out.println("Withdraw");
           System.out.println("View Account");
           System.out.println("Exit");

           System.out.println("Enter Choice: ");
           int choice = sc.nextInt();

           Switch(choice){

               Case 1:
               System.out.println();

           }
       }







        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.


    }
}