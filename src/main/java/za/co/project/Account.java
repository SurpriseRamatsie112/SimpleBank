package za.co.project;

import java.util.Objects;
import java.util.UUID;

public class Account {
    private final Bank bank;
    private final String id;

    public Account(Bank bank) {
        this.bank = bank;
        this.id = UUID.randomUUID().toString();
    }

    public String getId() {
        return id;
    }

    public Bank getBank() {
        return bank;
    }

    public double getBalance() {
        return bank.getBalance(this.id);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Account account = (Account) o;
        return bank.equals(account.bank) && id.equals(account.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bank, id);
    }

    @Override
    public String toString() {
        return "Account{" + "id='" + id + '\'' + ", balance=" + getBalance() + '}';
    }
}
