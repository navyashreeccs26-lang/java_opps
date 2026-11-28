import transaction.Account;
import reports.TransactionReport;

// Lab 5: main application importing both packages (transaction and reports).
public class Lab05_MainApp {
    public static void main(String[] args) {
        Account acc = new Account("SB100234567", 5000.00);

        System.out.println("--- Performing transactions ---");
        acc.deposit(2500.00);
        acc.withdraw(1200.00);
        acc.withdraw(10000.00);   // more than balance -> fails
        acc.deposit(-50);         // invalid -> fails
        acc.withdraw(800.50);

        System.out.println();
        new TransactionReport().generate(acc);
    }
}
