import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SavingsAccount acc = new SavingsAccount("123456", "Lakshmi Prasanna", 1000, 4.0);
        System.out.println("Welcome " + acc.getHolderName() + "! Balance: Rs." + acc.getBalance());

        while (true) {
            System.out.println("\n1. Deposit  2. Withdraw  3. Check Balance  4. Add Interest  5. History  6. Exit");
            System.out.print("Choose: ");
            int ch = sc.nextInt();
            if (ch == 6) break;
            if (ch == 1) { System.out.print("Deposit amount: "); acc.deposit(sc.nextDouble()); }
            else if (ch == 2) { System.out.print("Withdraw amount: "); acc.withdraw(sc.nextDouble()); }
            else if (ch == 3) { System.out.println("Balance: Rs." + acc.getBalance()); }
            else if (ch == 4) { acc.addInterest(); }
            else if (ch == 5) { acc.showHistory(); }
            else { System.out.println("Invalid choice!"); }
        }
        System.out.println("Thank you!");
        sc.close();
    }
}
