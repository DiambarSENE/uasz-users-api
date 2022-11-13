package sn.uasz.api.users.exception;

public class UserNotExistsException extends IllegalArgumentException {
    public UserNotExistsException(String msg) {
        super(msg);
    }
}
