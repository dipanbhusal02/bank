import com.sun.source.tree.WhileLoopTree;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank("My Developers Bank");
        bank.addAccount("John", 12345);
        bank.addAccount("Dipika", 3333);
        Scanner scanner = new Scanner(System.in);
        while (true) {

            System.out.println("Welcome to the Bank Application");
            System.out.println("Please select an option:");
            System.out.println("1. Bank Information");
            System.out.println("2. Perfrom Account Operations");
            int choice = scanner.nextInt();
            if (choice == 1) {
                System.out.println(bank.getBankName());
                System.out.println("All Accounts: ");
                bank.getAllAccountsNames().forEach(System.out::println);

            } else if (choice == 2) {
                System.out.println("Enter account number to perform operations:");
                int acnumber = scanner.nextInt();
                int operationChoice = 0;
                do {
                    System.out.println("Please enter what Operation you want to perform:");
                    System.out.println("1. Add Account");
                    System.out.println("2. Remove Account");
                    System.out.println("3. Deposit Money");
                    System.out.println("4. Withdraw Money");
                    System.out.println("5. Get Account Balance");
                    operationChoice = scanner.nextInt();


                    switch (operationChoice) {
                        case 1: {
                            System.out.println("Enter Account Holder Name:");
                            String name = scanner.next();
                            bank.addAccount(name, acnumber);
                            System.out.println("Account added successfully");
                            break;
                        }
                        case 2: {

                            bank.removeAccount(acnumber);
                            break;
                        }
                        case 3: {

                            System.out.println("Please enter the amount to deposit:");
                            double amount = scanner.nextDouble();
                            Account account = bank.accounts.get(String.valueOf(acnumber));
                            if (account != null) {
                                if (account.deposit(amount)) {
                                    System.out.println("Deposited " + amount + " to account " + acnumber);
                                } else {
                                    System.out.println("Invalid Deposit Amount");
                                }
                            } else {
                                System.out.println("Account not found");
                            }

                            break;
                        }
                        case 4: {

                            System.out.println("Please enter the amount to withdraw:");
                            double amount = scanner.nextDouble();
                            Account account = bank.accounts.get(String.valueOf(acnumber));
                            if (account != null) {
                                if (account.withdraw(amount)) {
                                    System.out.println("Withdrew " + amount + " from account " + acnumber);
                                }

                            } else {
                                System.out.println("Account not found");
                            }
                            break;
                        }
                        case 5: {

                            Account account = bank.accounts.get(String.valueOf(acnumber));
                            if (account != null) {
                                System.out.println("The balance for account " + acnumber + " is: " + account.getBalance());
                            } else {
                                System.out.println("Account not found");
                            }
                            break;
                        }
                        default: {
                            System.out.println("Invalid choice");
                            break;
                        }

                    }
                    System.out.println("New Balance is: "+bank.accounts.get(String.valueOf(acnumber)).getBalance());
                    System.out.println("Enter 0 to continue or -1 to exit:");
                    operationChoice = scanner.nextInt();
                } while (operationChoice != -1);

            }


        }

    }
}
