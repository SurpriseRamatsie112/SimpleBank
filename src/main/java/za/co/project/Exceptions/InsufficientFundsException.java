package za.co.project.Exceptions;

public class InsufficientFundsException extends Exception {
    public InsufficientFundsException() {
        super("Insufficient funds for the transfer.");
    }
}
