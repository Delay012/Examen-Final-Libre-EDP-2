package datos;

public class Especial extends Alumno implements ICalculable{


    @Override
    public double calcularCuota() {
        return saldo;
    }
}
