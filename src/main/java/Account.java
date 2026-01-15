public class Account {
    String userName;
    String accountNumber;
    Double balance;

    public Account(String userName, String accountNumber) {
        this.userName = userName;
        this.accountNumber = accountNumber;
        this.balance = 0.0;
    }


    public String getAccountNumber() {
        return accountNumber;
    }

    public Double getBalance() {

        return balance;
    }

    public boolean deposit(Double amount) {
        if  (amount > 0) {
            balance = balance + amount;
            return true;
        }
        else  {
            System.out.println("Invalid Deposit Amount");
            return false;
        }

    }

    public boolean withdraw(double amount) {
        if (balance >= amount) {
            balance = balance - amount;
            return true;
        }
        else  {
            System.out.println("Insufficient Balance");
            return false;
        }

    }

    public String getUserName() {
        return userName;
    }
}
