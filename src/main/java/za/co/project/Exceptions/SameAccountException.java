package za.co.project.Exceptions;

public class SameAccountException extends Exception {
    public SameAccountException() {
        super("Cannot transfer to the same account.");
    }
}

