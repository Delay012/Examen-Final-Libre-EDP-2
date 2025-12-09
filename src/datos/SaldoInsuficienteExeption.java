package datos;

public class SaldoInsuficienteExeption extends RuntimeException {
    public SaldoInsuficienteExeption(String message) {
        super(message);
    }
}
