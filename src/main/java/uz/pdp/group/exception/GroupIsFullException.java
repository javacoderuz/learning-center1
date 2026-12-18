package uz.pdp.group.exception;

public class GroupIsFullException extends RuntimeException {
    public GroupIsFullException(String message) {
        super(message);
    }
}