// BankAccountSystem.java
import java.util.ArrayList;
import java.util.Scanner;

// Main class
public class BankAccountSystem {
    public static void main(String[] args) {
        Bank bank = new Bank();
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            System.out.println("\n=== Bank Account System ===");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Display All Accounts");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            switch (choice) {
                case 1:
                    System.out.print("Enter account holder name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter initial deposit: ");
                    double initialDeposit = scanner.nextDouble();
                    bank.createAccount(name, initialDeposit);
                    break;
                    
                case 2:
                    System.out.print("Enter account number: ");
                    int accNumDeposit = scanner.nextInt();
                    System.out.print("Enter deposit amount: ");
                    double depositAmount = scanner.nextDouble();
                    bank.deposit(accNumDeposit, depositAmount);
                    break;
                    
                case 3:
                    System.out.print("Enter account number: ");
                    int accNumWithdraw = scanner.nextInt();
                    System.out.print("Enter withdrawal amount: ");
                    double withdrawAmount = scanner.nextDouble();
                    bank.withdraw(accNumWithdraw, withdrawAmount);
                    break;
                    
                case 4:
                    System.out.print("Enter account number: ");
                    int accNumBalance = scanner.nextInt();
                    bank.checkBalance(accNumBalance);
                    break;
                    
                case 5:
                    bank.displayAllAccounts();
                    break;
                    
                case 6:
                    System.out.println("Thank you for using our Bank System!");
                    scanner.close();
                    return;
                    
                default:
                    System.out.println("Invalid option! Please try again.");
            }
        }
    }
}

// Bank class to manage accounts
class Bank {
    private ArrayList<BankAccount> accounts;
    private int nextAccountNumber;
    
    public Bank() {
        accounts = new ArrayList<>();
        nextAccountNumber = 1001; // Starting account number
    }
    
    public void createAccount(String accountHolder, double initialDeposit) {
        BankAccount newAccount = new BankAccount(nextAccountNumber, accountHolder, initialDeposit);
        accounts.add(newAccount);
        System.out.println("Account created successfully!");
        System.out.println("Account Number: " + nextAccountNumber);
        nextAccountNumber++;
    }
    
    public void deposit(int accountNumber, double amount) {
        BankAccount account = findAccount(accountNumber);
        if (account != null) {
            account.deposit(amount);
        } else {
            System.out.println("Account not found!");
        }
    }
    
    public void withdraw(int accountNumber, double amount) {
        BankAccount account = findAccount(accountNumber);
        if (account != null) {
            account.withdraw(amount);
        } else {
            System.out.println("Account not found!");
        }
    }
    
    public void checkBalance(int accountNumber) {
        BankAccount account = findAccount(accountNumber);
        if (account != null) {
            account.displayBalance();
        } else {
            System.out.println("Account not found!");
        }
    }
    
    public void displayAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts found!");
            return;
        }
        
        System.out.println("\n=== All Accounts ===");
        for (BankAccount account : accounts) {
            account.displayAccountInfo();
            System.out.println("----------------------");
        }
    }
    
    private BankAccount findAccount(int accountNumber) {
        for (BankAccount account : accounts) {
            if (account.getAccountNumber() == accountNumber) {
                return account;
            }
        }
        return null;
    }
}

// BankAccount class
class BankAccount {
    private int accountNumber;
    private String accountHolder;
    private double balance;
    
    public BankAccount(int accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }
    
    public int getAccountNumber() {
        return accountNumber;
    }
    
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount);
            System.out.println("New Balance: $" + balance);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }
    
    public void withdraw(double amount) {
        if (amount > 0) {
            if (balance >= amount) {
                balance -= amount;
                System.out.println("Withdrawn: $" + amount);
                System.out.println("New Balance: $" + balance);
            } else {
                System.out.println("Insufficient funds!");
            }
        } else {
            System.out.println("Invalid withdrawal amount!");
        }
    }
    
    public void displayBalance() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Current Balance: $" + balance);
    }
    
    public void displayAccountInfo() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: $" + balance);
    }
}