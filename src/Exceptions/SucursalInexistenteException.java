package Exceptions;

public class SucursalInexistenteException extends Throwable {
    public SucursalInexistenteException() {
    }

    public SucursalInexistenteException(String message) {
        super(message);
    }

    public SucursalInexistenteException(String message, Throwable cause) {
        super(message, cause);
    }

    public SucursalInexistenteException(Throwable cause) {
        super(cause);
    }

    public SucursalInexistenteException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }

}
