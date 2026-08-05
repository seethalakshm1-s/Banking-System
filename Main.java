import java.util.ArrayList;
import java.util.Scanner;

class BankAccount {

    int accountNumber;
    String accountHolder;
    double balance;

    BankAccount(int accountNumber, String accountHolder, double balance) {

        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;

    }
    void displayAccount() {

        System.out.println("----------------------");
        System.out.println("Account No : " + accountNumber);
        System.out.println("Name       : " + accountHolder);
        System.out.println("Balance    : " + balance);

    }

}
public class Main{
    static ArrayList<BankAccount> accounts = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
        public static void main(String[] args) {
        while(true) {
            System.out.println("\n======================");
            System.out.println("   BANKING SYSTEM");
            System.out.println("======================");

            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Display Accounts");
            System.out.println("6. Delete Account");
            System.out.println("7. Transfer Money");
            System.out.println("8. Exit");


            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();
            switch(choice) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    depositMoney();
                    break;
                case 3:
                    withdrawMoney();
                    break;
                case 4:
                    checkBalance();
                    break;
                case 5:
                    displayAccounts();
                    break;
                case 6:
                    deleteAccount();
                    break;
                case 7:
                    transferMoney();
                    break;

                case 8:
                    System.out.println("Thank you!");
                    System.exit(0);
                default:
                    System.out.println("Invalid Choice");

            }

        }

    }
    static void createAccount() {
        System.out.print("Enter Account Number: ");
        int number = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        BankAccount account =new BankAccount(number, name, balance);
        accounts.add(account);
        System.out.println( "Account Created Successfully!");

    }
    static BankAccount searchAccount(int number) {
        for(BankAccount account : accounts) {
         if(account.accountNumber == number) {
                return account;
            }
        }
        return null;
    }

    static void depositMoney() {
        System.out.print("Enter Account Number: ");
        int number = sc.nextInt();

        BankAccount account = searchAccount(number);
        if(account != null) {
            System.out.print("Enter Amount: ");
            double amount = sc.nextDouble();
            account.balance += amount;
            System.out.println("Deposit Successful!");
        }
        else {
            System.out.println( "Account Not Found!");
        }
    }
    static void withdrawMoney() {
    System.out.print("Enter Account Number: ");
    int number = sc.nextInt();

    BankAccount account = searchAccount(number);

    if (account != null) {
        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("Withdrawal amount must be greater than 0!");
        }
        else if (amount > account.balance) {
            System.out.println("Insufficient Balance!");
        }
        else {
            account.balance -= amount;
            System.out.println("Withdrawal Successful!");
        }
    }
    else {
        System.out.println("Account Not Found!");
    }
}
    static void transferMoney() {

    System.out.print("Enter Sender Account Number: ");
    int senderNo = sc.nextInt();

    System.out.print("Enter Receiver Account Number: ");
    int receiverNo = sc.nextInt();

    
    if (senderNo == receiverNo) {
        System.out.println("Sender and Receiver accounts cannot be the same!");
        return;
    }

    BankAccount sender = searchAccount(senderNo);
    BankAccount receiver = searchAccount(receiverNo);

    if (sender == null || receiver == null) {
        System.out.println("One or both accounts not found!");
        return;
    }

    System.out.print("Enter Amount: ");
    double amount = sc.nextDouble();

    if (amount <= 0) {
        System.out.println("Invalid Amount!");
    } else if (sender.balance < amount) {
        System.out.println("Insufficient Balance!");
    } else {
        sender.balance -= amount;
        receiver.balance += amount;
        System.out.println("Money Transferred Successfully!");
    }
}
    static void checkBalance() {
        System.out.print("Enter Account Number: ");
        int number = sc.nextInt();

        BankAccount account = searchAccount(number);
        if(account != null) {
            System.out.println( "Current Balance: " + account.balance);
        }
        else {
             System.out.println("Account Not Found!");

        }
    }
    static void displayAccounts() {
          if(accounts.size() == 0) {
            System.out.println("No Accounts Available");
        }
        else {
            for(BankAccount account : accounts) {
                 account.displayAccount();
            }
        }
    }
    static void deleteAccount() {
        System.out.print("Enter Account Number: ");
        int number = sc.nextInt();

       BankAccount account = searchAccount(number);
        if (account != null) {
            accounts.remove(account);
            System.out.println("Account Deleted Successfully!");
        }   
        else {
            System.out.println("Account Not Found!");
        }
     }
}
