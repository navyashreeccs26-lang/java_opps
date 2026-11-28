package reports;

import transaction.Account;

// Lab 5: package 'reports' - generates a transaction report for an Account.
public class TransactionReport {
    public void generate(Account acc) {
        System.out.println("==================================================");
        System.out.println("          TRANSACTION REPORT");
        System.out.println("==================================================");
        System.out.println("Account Number : " + acc.getAccountNumber());
        System.out.println("--------------------------------------------------");
        int n = 1;
        for (String entry : acc.getHistory()) {
            System.out.printf("%2d. %s%n", n++, entry);
        }
        System.out.println("--------------------------------------------------");
        System.out.printf("Closing Balance: Rs. %.2f%n", acc.getBalance());
        System.out.println("==================================================");
    }
}
