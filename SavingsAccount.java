public class SavingsAccount extends Account {
    private double interestRate; // Eg: 4.0 means 4%

    public SavingsAccount(String accNo, String name, double balance, double rate) {
        super(accNo, name, balance);
        this.interestRate = rate;
    }

    public double getInterestRate() { return interestRate; }

    public void addInterest() {
        double interest = getBalance() * interestRate / 100.0;
        deposit(interest);
        System.out.println("Interest added: Rs." + interest);
    }
}
