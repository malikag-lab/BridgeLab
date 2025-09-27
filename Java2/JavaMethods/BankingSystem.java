abstract class BankAccount {
    private int accountNumber;
    private String holderName;
    private double balance;

    BankAccount(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    int getAccountNumber() {
        return accountNumber;
    }

    String getHolderName() {
        return holderName;
    }

    double getBalance() {
        return balance;
    }

    void setBalance(double balance) {
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount + " | New Balance: $" + balance);
        } else {
            System.out.println("Deposit amount must be positive!");
        }
    }

    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: $" + amount + " | New Balance: $" + balance);
        } else {
            System.out.println("Invalid withdrawal amount or insufficient funds!");
        }
    }

    abstract double calculateInterest();

    public void displayDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: $" + balance);
    }
}

interface Loanable {
    public void applyForLoan(double amount);
    public boolean calculateLoanEligibility();
}

class SavingsAccount extends BankAccount implements Loanable {
    private double interestRate = 0.04;
    private double requestedLoan;

    SavingsAccount(int accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }

    double calculateInterest() {
        return getBalance() * interestRate;
    }

    public void applyForLoan(double amount) {
        requestedLoan = amount;
        System.out.println("Loan of $" + amount + " applied for Savings Account.");
    }

    public boolean calculateLoanEligibility() {
        boolean eligible = getBalance() >= 1000;
        if (eligible) {
            System.out.println("Loan Approved for $" + requestedLoan);
        } else {
            System.out.println("Loan Denied due to low balance.");
        }
        return eligible;
    }
}

class CurrentAccount extends BankAccount implements Loanable {
    private double interestRate = 0.02;
    private double requestedLoan;

    CurrentAccount(int accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }

    double calculateInterest() {
        return getBalance() * interestRate;
    }

    public void applyForLoan(double amount) {
        requestedLoan = amount;
        System.out.println("Loan of $" + amount + " applied for Current Account.");
    }

    public boolean calculateLoanEligibility() {
        boolean eligible = getBalance() >= 5000;
        if (eligible) {
            System.out.println("Loan Approved for $" + requestedLoan);
        } else {
            System.out.println("Loan Denied due to low balance.");
        }
        return eligible;
    }
}

public class BankingSystem {
    public static void main(String[] args) {
        BankAccount acc1 = new SavingsAccount(101, "Alice", 2000);
        acc1.displayDetails();
        acc1.deposit(500);
        acc1.withdraw(700);
        double interest1 = acc1.calculateInterest();
        System.out.println("Interest Earned: $" + interest1);
        ((Loanable) acc1).applyForLoan(3000);
        ((Loanable) acc1).calculateLoanEligibility();
        System.out.println("---------------------------------");

        BankAccount acc2 = new CurrentAccount(202, "Bob", 8000);
        acc2.displayDetails();
        acc2.deposit(2000);
        acc2.withdraw(3000);
        double interest2 = acc2.calculateInterest();
        System.out.println("Interest Earned: $" + interest2);
        ((Loanable) acc2).applyForLoan(10000);
        ((Loanable) acc2).calculateLoanEligibility();
        System.out.println("---------------------------------");
    }
}
