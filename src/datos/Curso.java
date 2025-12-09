package datos;

import persistencia.Grabable;
import persistencia.Registro;

import java.io.IOException;
import java.io.RandomAccessFile;

public class Curso implements Grabable {
    protected int codCurso;
    protected String nomCurso;
    protected int cantHoras;
    protected double cuotaMensual;
    protected boolean estado;

    private static int TAMARCHIVO = 100; // cantidad de registros que tendra el archivo
    private static int TAMAREG = 77;

    public Curso(int codCurso, String nomCurso, int cantHoras, double cuotaMensual, boolean estado) {
        this.codCurso = codCurso;
        this.nomCurso = nomCurso;
        this.cantHoras = cantHoras;
        this.cuotaMensual = cuotaMensual;
        this.estado = estado;
    }

    public int getCodCurso() {
        return codCurso;
    }

    public void setCodCurso(int codCurso) {
        this.codCurso = codCurso;
    }

    public String getNomCurso() {
        return nomCurso;
    }

    public void setNomCurso(String nomCurso) {
        this.nomCurso = nomCurso;
    }

    public int getCantHoras() {
        return cantHoras;
    }

    public void setCantHoras(int cantHoras) {
        this.cantHoras = cantHoras;
    }

    public double getCuotaMensual() {
        return cuotaMensual;
    }

    public void setCuotaMensual(double cuotaMensual) {
        this.cuotaMensual = cuotaMensual;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    @Override
    public int tamRegistro(){return TAMAREGREG;}

    @Override
    public int tamArchivo() {
        return 0;
    }

    @Override
    public void grabar(RandomAccessFile a) {
        try {
            a.writeInt(codCurso);
            Registro.writeString(a, nomCurso, 30);
            a.writeInt(cantHoras);
            a.writeDouble(cuotaMensual);

        } catch (IOException e) {
            System.out.println("Error al grabar el registro: " + e.getMessage());
            System.exit(1);
        }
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
