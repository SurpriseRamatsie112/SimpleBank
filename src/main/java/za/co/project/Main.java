package za.co.project;

public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();

        Account account1 = bank.createAccount(100.0);
        Account account2 = bank.createAccount(50.0);

        System.out.println("Initial balances:");
        System.out.println(account1);
        System.out.println(account2);

        try {
            bank.transfer(account1, account2, 30.0);
            System.out.println("After transfer:");
            System.out.println(account1);
            System.out.println(account2);
        } catch (Exception e) {
            System.err.println("Transfer failed: " + e.getMessage());
        }

        System.out.println("Transfer Log:");
        bank.getTransferLog().forEach(System.out::println);
    }
}
