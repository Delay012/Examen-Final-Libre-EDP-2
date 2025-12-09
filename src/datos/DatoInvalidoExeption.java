package datos;

public class DatoInvalidoExeption extends RuntimeException {
    public DatoInvalidoExeption(String message) {
        super(message);
    }
}
