import java.util.ArrayList;
import java.util.Scanner;

class Account {
    protected String accountHolder;
    protected double balance;
    protected ArrayList<String> history;

    public Account(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
        this.history = new ArrayList<>();
    }

    public void deposit(double amount) {
        balance += amount;
        history.add("Deposited: ₹" + amount);
        System.out.println("✅ Deposit Successful!");
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("❌ Insufficient Balance!");
        } else {
            balance -= amount;
            history.add("Withdrawn: ₹" + amount);
            System.out.println("✅ Withdrawal Successful!");
        }
    }

    public void showBalance() {
        System.out.println("💰 Current Balance: ₹" + balance);
    }

    public void showHistory() {
        if(history.isEmpty()) {
            System.out.println("📌 No Transactions Yet!");
        } else {
            System.out.println("\n📜 Transaction History:");
            for(String t : history) {
                System.out.println(t);
            }
        }
    }
}
class SavingsAccount extends Account {
    private double interestRate = 0.05;

    public SavingsAccount(String accountHolder, double balance) {
        super(accountHolder, balance);
    }

    @Override
    public void deposit(double amount) {
        double bonus = amount * interestRate;
        balance += (amount + bonus);
        history.add("Deposited: ₹" + amount + " + Interest Bonus ₹" + bonus);
        System.out.println("✅ Deposit Successful with Interest Bonus!");
    }
}

public class BankApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();
        SavingsAccount acc = new SavingsAccount(name, 0);

        int choice;

        do {
            System.out.println("\n===== BANK ACCOUNT MENU =====");
            System.out.println("1. Deposit Money");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Check Balance");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");
            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Amount: ₹");
                    double d = sc.nextDouble();
                    acc.deposit(d);
                    break;
                case 2:
                    System.out.print("Enter Amount: ₹");
                    double w = sc.nextDouble();
                    acc.withdraw(w);
                    break;
                case 3:
                    acc.showBalance();
                    break;
                case 4:
                    acc.showHistory();
                    break;
                case 5:
                    System.out.println("🏦 Thank You for Banking with Us!");
                    break;
                default:
                    System.out.println("⚠ Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}