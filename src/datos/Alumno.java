package datos;

import persistencia.Grabable;

import java.io.RandomAccessFile;

public class Alumno extends Persona implements ICalculable, Grabable {
    protected int codCurso;
    protected double saldo;
    protected char estadoCuenta; //A = activa // B = Bloqueado
    protected char tipoA;

    private static int TAMARCHIVO = 100; // cantidad de registros que tendra el archivo
    private static int TAMAREG = 83;

    public Alumno(int codCurso, double saldo, char estadoCuenta, char tipoA) {
        this.codCurso = codCurso;
        this.saldo = saldo;
        this.estadoCuenta = 'A';
        this.tipoA = tipoA;


    }

    public Alumno() {
    }

    //------Getters y Setters------

    public int getCodCurso() {
        return codCurso;
    }

    public void setCodCurso(int codCurso) {
        this.codCurso = codCurso;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public char getEstadoCuenta() {
        return estadoCuenta;
    }

    public void setEstadoCuenta(char estadoCuenta) {
        this.estadoCuenta = estadoCuenta;
    }

    public char getTipoA() {
        return tipoA;
    }

    public void setTipoA(char tipoA) {
        this.tipoA = tipoA;
    }

    public boolean esSaldoSuficiente(){
        return false;
    }

    @Override
    public double calcularCuota() {
        return saldo;
    }

    @Override
    public int tamRegistro() {
        return TAMAREG;
    }

    @Override
    public int tamArchivo() {
        return TAMARCHIVO;
    }

    @Override
    public void grabar(RandomAccessFile a) {

    }

    @Override
    public void leer(RandomAccessFile a) {

    }

    @Override
    public void mostrarRegistro() {

    }

    @Override
    public void cargarDatos() {

    }
}
