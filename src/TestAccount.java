// Program Name: CSC372_CTA1
// Author: Tanjina Islam Shorna
// Date: April 19, 2026
// __________________________________-

// TestAccount.java
public class TestAccount {

    public static void main(String[] args) {

        CheckingAccount account = new CheckingAccount();

        account.setFirstName("Tanjina");
        account.setLastName("Shorna");
        account.setAccountID(12345);
        account.setInterestRate(1.5);

        account.deposit(500);
        account.processWithdrawal(300); // will cause overdraft

        account.displayAccount();
    }
}