
import java.util.*;

class Expense {
    String payer;
    double amount;
    String purpose;

    Expense(String payer, double amount, String purpose) {
        this.payer = payer;
        this.amount = amount;
        this.purpose = purpose;
    }
}

public class MessBillSplitter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> members = new ArrayList<>();
        ArrayList<Expense> expenses = new ArrayList<>();
        HashMap<String, Double> balance = new HashMap<>();

        System.out.println("===== MESS BILL SPLITTER =====");

        System.out.print("Enter number of members: ");
        int n = sc.nextInt();
        sc.nextLine();

        if (n <= 0) {
            System.out.println("Invalid member count.");
            sc.close();
            return;
        }

        for (int i = 0; i < n; i++) {
            System.out.print("Enter member name: ");
            String name = sc.nextLine().trim();

            if (name.isEmpty() || members.contains(name)) {
                System.out.println("Invalid or duplicate name.");
                i--;
                continue;
            }

            members.add(name);
            balance.put(name, 0.0);
        }

        System.out.print("Enter number of expenses: ");
        int count = sc.nextInt();
        sc.nextLine();

        double total = 0;

        for (int i = 0; i < count; i++) {

            System.out.println("\nExpense " + (i + 1));

            System.out.print("Paid by: ");
            String payer = sc.nextLine().trim();

            System.out.print("Enter amount: ");
            double amount = sc.nextDouble();
            sc.nextLine();

            System.out.print("Enter purpose: ");
            String purpose = sc.nextLine();

            if (!balance.containsKey(payer) ||
                !Double.isFinite(amount) || amount <= 0) {
                System.out.println("Invalid expense. Try again.");
                i--;
                continue;
            }

            expenses.add(new Expense(payer, amount, purpose));

            balance.put(payer, balance.get(payer) + amount);

            total += amount;
        }

        double share = total / members.size();

        System.out.println("\n===== EXPENSE HISTORY =====");

        for (Expense e : expenses) {
            System.out.printf("%s paid Rs. %.2f for %s%n",
                    e.payer, e.amount, e.purpose);
        }

        System.out.println("\n===== BILL SUMMARY =====");

        System.out.printf("Total expense: Rs. %.2f%n", total);
        System.out.printf("Share per member: Rs. %.2f%n", share);

        System.out.println("\n===== MEMBER BALANCES =====");

        for (String name : members) {

            double remaining = balance.get(name) - share;

            balance.put(name, remaining);

            if (remaining > 0.005) {
                System.out.printf("%s will receive Rs. %.2f%n",
                        name, remaining);
            } else if (remaining < -0.005) {
                System.out.printf("%s owes Rs. %.2f%n",
                        name, -remaining);
            } else {
                System.out.println(name + " is settled.");
            }
        }

        System.out.println("\n===== PAYMENT SETTLEMENT =====");

        settlePayments(members, balance);

        sc.close();
    }

    static void settlePayments(ArrayList<String> members,
                               HashMap<String, Double> balance) {

        for (String sender : members) {

            for (String receiver : members) {

                double senderBalance = balance.get(sender);
                double receiverBalance = balance.get(receiver);

                if (senderBalance < -0.005 &&
                    receiverBalance > 0.005) {

                    double payment = Math.min(
                            -senderBalance, receiverBalance);

                    System.out.printf("%s pays %s Rs. %.2f%n",
                            sender, receiver, payment);

                    balance.put(sender, senderBalance + payment);
                    balance.put(receiver, receiverBalance - payment);
                }
            }
        }

        System.out.println("\nSettlement calculation completed.");
    }
}
