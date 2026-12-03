import java.util.ArrayList;
import java.util.List;

// Q13. Banking Transactions
public class Q13_BankingTransactions {

    static class Account {
        private final String accountNo;
        private final String holderName;
        private double balance;
        private final List<String> logs = new ArrayList<>();

        Account(String accountNo, String holderName, double balance) {
            this.accountNo = accountNo;
            this.holderName = holderName;
            this.balance = balance;
        }

        // Core helper so all overloaded transfer methods share validation & logging
        private void executeTransfer(double amount, Account to, String remark, boolean notifyBySms) {
            if (to == null) {
                throw new IllegalArgumentException("Recipient account cannot be null.");
            }
            if (to == this) {
                throw new IllegalArgumentException("Cannot transfer to the same account.");
            }
            if (amount <= 0) {
                throw new IllegalArgumentException("Transfer amount must be positive.");
            }
            if (amount > balance) {
                throw new IllegalStateException("Insufficient balance in " + accountNo);
            }

            this.balance -= amount;
            to.balance += amount;

            String msg = String.format("Transferred Rs. %.2f from %s to %s [%s]",
                    amount, this.accountNo, to.accountNo, remark);
            this.logs.add("DEBIT: " + msg);
            to.logs.add("CREDIT: " + msg);

            if (notifyBySms) {
                System.out.println("[SMS Alert] " + msg);
            }
        }

        public void transfer(double amount, Account to) {
            transfer(amount, to, "General Transfer");
        }

        public void transfer(double amount, Account to, String remark) {
            executeTransfer(amount, to, remark, false);
        }

        public void transfer(double amount, Account to, boolean notifyBySms) {
            executeTransfer(amount, to, "General Transfer", notifyBySms);
        }

        public void transfer(Account to, double amount) {
            transfer(amount, to);
        }

        public void printStatement() {
            System.out.println("\nAccount: " + accountNo + " (" + holderName + ") | Balance: Rs. "
                    + String.format("%.2f", balance));
            for (String log : logs) {
                System.out.println("  - " + log);
            }
        }
    }

    public static void main(String[] args) {
        Account acc1 = new Account("AC101", "Arjun", 5000.0);
        Account acc2 = new Account("AC102", "Sneha", 2000.0);

        acc1.transfer(500, acc2);
        acc1.transfer(1000, acc2, "Hostel Rent");
        acc2.transfer(300, acc1, true);
        acc1.transfer(acc2, 100);

        /*
         * Note on transfer(100, acc) vs transfer(acc, 100):
         * In Java, argument order determines which overload runs: (double, Account) vs
         * (Account, double). Even if both delegate to the same logic, offering both
         * orders is poor API design because callers can accidentally swap arguments,
         * and parameter order becomes inconsistent across the codebase.
         */

        acc1.printStatement();
        acc2.printStatement();
    }
}
