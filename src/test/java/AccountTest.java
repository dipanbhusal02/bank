import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AccountTest {
    Account account;

    @BeforeEach
    void setUp() {
        account = new Account("Ram", "ABC123");
    }

    @Test
    void testNameAccountNumber() {

        assertEquals("Ram", account.getUserName());
        assertEquals("ABC123", account.getAccountNumber());
        Account account1 = new Account("Sita", "SDC123");
        assertEquals("Sita", account1.getUserName());
        assertEquals("SDC123", account1.getAccountNumber());
    }

    @Test
    void testBalanceIsZeroOnCreation() {
        assertEquals(0, account.getBalance());
    }
    @Test
void testCanDepositMoney() {
        assertTrue(account.deposit(500.0));

        assertEquals(500.0, account.getBalance());
        assertTrue(account.deposit(300.0));
        assertEquals(800.0, account.getBalance());
    }
    @Test
    void testCanWithdrawMoney() {
        assertTrue(account.deposit(1000.0));

        assertTrue(account.withdraw(400.0));
        assertEquals(600.0, account.getBalance());
        assertTrue(account.withdraw(200.0));
        assertEquals(400.0, account.getBalance());

    }
    @Test
    void testCannotWithdrawMoreThanBalance() {
        assertTrue(account.deposit(300.0));
        assertFalse(account.withdraw(500.0));
        assertEquals(300.0, account.getBalance());
    }
    @Test
    void testCannotDepositNegativeAmount() {
        assertTrue(account.deposit(200.0));
        assertFalse(account.deposit(-100.0));
        assertEquals(200.0, account.getBalance());
    }

}
