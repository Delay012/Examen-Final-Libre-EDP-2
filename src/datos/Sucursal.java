package datos;

import entradaDatos.Consola;
import persistencia.Grabable;
import persistencia.Registro;

import java.io.IOException;
import java.io.RandomAccessFile;

public class Sucursal implements Grabable {
    private static final int TAMAREGREG = 65; //int 4, string30 60, boolean 1
    protected int codSuc;
    protected String denominacion;
    protected boolean estado;

    private static int TAMARCHIVO = 100; // cantidad de registros que tendra el archivo

    public Sucursal() {
        this.codSuc = codSuc;
        this.denominacion = denominacion;
        this.estado = estado;
    }

    public static int getTAMARCHIVO() {
        return TAMARCHIVO;
    }

    public static void setTAMARCHIVO(int TAMARCHIVO) {
        Sucursal.TAMARCHIVO = TAMARCHIVO;
    }

    //GETTERS Y SETTERS//

    public int getCodSuc() {
        return codSuc;
    }

    public void setCodSuc(int codSuc) {
        this.codSuc = codSuc;
    }

    public String getDenominacion() {
        return denominacion;
    }

    public void setDenominacion(String nomCurso) {
        this.denominacion = nomCurso;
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
            a.writeInt(codSuc);
            Registro.writeString(a, denominacion, 30);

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
        do {
            System.out.print("Codigo de sucursal--> ");
            codSuc = Consola.readInt();
        } while (codSuc < 0);
        do {
            System.out.print("Nombre y Apellido--> ");
            denominacion = Consola.readLine();
        } while (denominacion.equals(""));
    }
    }
