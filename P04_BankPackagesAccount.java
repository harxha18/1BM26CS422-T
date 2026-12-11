// Note: To run with separate packages in jGRASP/CLI:
// Save Account in transaction/Account.java (with: package transaction;)
// Save ReportGenerator in reports/ReportGenerator.java (with: package reports; import transaction.Account;)
// Save P04_BankPackagesAccount in default folder (with: import transaction.Account; import reports.ReportGenerator;)

class Account {
    private String accountNumber;
    private double balance;

    public Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: Rs. " + amount);
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: Rs. " + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }
}

class ReportGenerator {
    public void generateReport(Account acc) {
        System.out.println("
--- Account Transaction Report ---");
        System.out.println("Account Number : " + acc.getAccountNumber());
        System.out.println("Current Balance: Rs. " + acc.getBalance());
    }
}

public class P04_BankPackagesAccount {
    public static void main(String[] args) {
        Account acc = new Account("SB100245", 5000.0);
        acc.deposit(2500.0);
        acc.withdraw(1200.0);

        ReportGenerator report = new ReportGenerator();
        report.generateReport(acc);
    }
}
