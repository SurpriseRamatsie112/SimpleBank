package za.co.project;

import org.junit.jupiter.api.Test;
import za.co.project.Exceptions.SameAccountException;

import static org.junit.jupiter.api.Assertions.*;


public class Banktest {
    @Test
    void testSuccessfulTransfer() throws Exception {
        Bank bank = new Bank();
        Account acc1 = bank.createAccount(100);
        Account acc2 = bank.createAccount(50);

        bank.transfer(acc1, acc2, 30);
        assertEquals(70, bank.getBalance(acc1.getId()));
        assertEquals(80, bank.getBalance(acc2.getId()));
    }

    @Test
    void testTransferSameAccountThrows() {
        Bank bank = new Bank();
        Account acc = bank.createAccount(100);

        assertThrows(SameAccountException.class, () -> bank.transfer(acc, acc, 10));
    }
}
