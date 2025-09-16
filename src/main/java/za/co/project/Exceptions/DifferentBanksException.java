package za.co.project.Exceptions;

public class DifferentBanksException extends Exception {
    public DifferentBanksException() {
        super("Cannot transfer between different banks.");
    }
}
