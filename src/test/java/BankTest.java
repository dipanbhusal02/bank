import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collection;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class BankTest {
    Bank bank;

    @BeforeEach
    void setUp() {
        bank = new Bank("My Developers Bank");
    }

    @Test
    void getBankName() {

        assertEquals("My Developers Bank", bank.getBankName());
    }



    @Test
    void testAddAccount() {
        Bank bank = new Bank("Test Bank");

        // Add account
        bank.addAccount("Alice", 1001);//change to string

        Collection<String> allAccounts = bank.getAllAccountsNames();
        assertEquals(1, allAccounts.size());
        boolean found = allAccounts.stream()
                .anyMatch(acc -> acc.intern().equals("Alice"));

        assertTrue(found, "Alice should be in the accounts");
    }
    @Test
    void testGetAllAccountsNames(){

        bank.addAccount("Bob", 2002);
        bank.addAccount("Charlie", 3003);
        Collection<String> expectedNames = Arrays.asList("Bob", "Charlie");
        assertEquals(expectedNames, bank.getAllAccountsNames());
    }
    @Test
    void testRemoveAccount(){
        bank.addAccount("David", 4004);
        bank.addAccount("Eve", 5005);
        bank.removeAccount(4004);
        Collection<String> expectedNames = Arrays.asList("Eve");
        assertEquals(expectedNames, bank.getAllAccountsNames());
    }
    @Test
    void testDepositToAccount(){
        bank.addAccount("Frank", 6006);
        // Deposit money to Frank's account
        Account frankAccount = bank.accounts.get("6006");//create get accounts method instead of direct access
        frankAccount.deposit(1000.0);
        frankAccount.deposit(1000.0);
        assertEquals(2000.0, frankAccount.getBalance());
    }
    @Test
    void testWithdrawFromAccount(){
        bank.addAccount("Grace", 7007);
        // Deposit money to Grace's account
        Account graceAccount = bank.accounts.get("7007");//create get accounts method instead of direct access
        graceAccount.deposit(1500.0);
        // Withdraw money
        graceAccount.withdraw(500.0);
        graceAccount.withdraw(1200.0);
        assertEquals(1000.0, graceAccount.getBalance());
    }

}
