// CheckingAccount.java
public class CheckingAccount extends BankAccount {

    private double interestRate;

    // Setter for interest rate
    public void setInterestRate(double rate) {
        interestRate = rate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    // Process withdrawal with overdraft fee
    public void processWithdrawal(double amount) {
        balance -= amount;

        if (balance < 0) {
            balance -= 30; // overdraft fee
            System.out.println("Overdraft! A $30 fee has been applied.");
        }
    }

    // Display full account info
    public void displayAccount() {
        accountSummary();
        System.out.println("Interest Rate: " + interestRate + "%");
    }
}