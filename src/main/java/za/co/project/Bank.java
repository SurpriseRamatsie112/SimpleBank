package za.co.project;

import za.co.project.Exceptions.DifferentBanksException;
import za.co.project.Exceptions.InsufficientFundsException;
import za.co.project.Exceptions.SameAccountException;

import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

public class Bank {
    private Map<String, Double> accounts = new HashMap<>();
    private List<String> transferLog = new ArrayList<>();

    public Account createAccount(double initialBalance) {
        Account account = new Account(this);
        accounts.put(account.getId(), initialBalance);
        return account;
    }

    public double getBalance(String accountId) {
        return accounts.getOrDefault(accountId, 0.0);
    }

    public void transfer(Account from, Account to, double amount)
            throws SameAccountException, DifferentBanksException, InsufficientFundsException {

        if (from.equals(to)) {
            throw new SameAccountException();
        }

        if (!from.getBank().equals(to.getBank())) {
            throw new DifferentBanksException();
        }

        if (getBalance(from.getId()) < amount) {
            throw new InsufficientFundsException();
        }

        accounts.put(from.getId(), getBalance(from.getId()) - amount);
        accounts.put(to.getId(), getBalance(to.getId()) + amount);

        transferLog.add("Transferred " + amount + " from " + from.getId() + " to " + to.getId());
    }

    public List<String> getTransferLog() {
        return List.copyOf(transferLog);
    }

    @Override
    public String toString() {
        return "Bank{" + "accounts=" + accounts + '}';
    }
}
