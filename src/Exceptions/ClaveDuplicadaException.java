package Exceptions;

public class ClaveDuplicadaException extends Throwable {
    public ClaveDuplicadaException() {
    }

    public ClaveDuplicadaException(String message) {
        super(message);
    }

    public ClaveDuplicadaException(String message, Throwable cause) {
        super(message, cause);
    }

    public ClaveDuplicadaException(Throwable cause) {
        super(cause);
    }

    public ClaveDuplicadaException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
    
    }


