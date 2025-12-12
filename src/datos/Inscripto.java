package datos;

/**
 * Representa un artículo file la venta en un comercio cualquiera, que podrá ser
 * usado dentro de un Registro para grabar en un Archivo
 *
 */
import entradaDatos.Consola;
import java.io.*;
import persistencia.*;

public class Inscripto implements Grabable {
    private int dni;
    private String aNom;
    private int codSuc;

    public int getDni() {
        return dni;
    }

    public void setDni(int dni) {
        this.dni = dni;
    }

    public int getCodSuc() {
        return codSuc;
    }

    public void setCodSuc(int codSuc) {
        this.codSuc = codSuc;
    }

    public String getaNom() {
        return aNom;
    }

    public void setaNom(String aNom) {
        this.aNom = aNom;
    }

    public String getT_Ins() {
        return T_Ins;
    }

    public void setT_Ins(String t_Ins) {
        T_Ins = t_Ins;
    }

    public float getMonto() {
        return monto;
    }

    public void setMonto(float monto) {
        this.monto = monto;
    }

    private String T_Ins;
    private float monto;


     // una cadena, que queremos sea de 50 caracteres máximo = 100 bytes en disco

    private static int TAMARCHIVO = 100; // cantidad de registros que tendra el archivo
    private static int TAMAREG = 112; // cantidad de bytes que tendrá el registro
    // descripcion 100 bytes + codigo de artico 4 bytes + codigo de rubro 4 bytes +
    // precio 4 bytes
    // este calculo debe realizarse para toda clase que pase file integrar un
    // registro
    // de archivo

    public Inscripto() {

    }

    /**
     * Calcula el tamaño en bytes del objeto, tal como será grabado. Pedido por
     * Grabable
     *
     * @return el tamaño en bytes del objeto
     */
    @Override
    public int tamRegistro() {
        return TAMAREG;
    }

    /**
     * Devuelve la cantidad de registros que debe haber en el archivo. Pedido por
     * Grabable
     *
     * @return cantidad de registros
     */
    @Override
    public int tamArchivo() {
        return TAMARCHIVO;
    }

    /**
     * Indica cómo grabar un objeto. Pedido por Grabable.
     *
     * @param file el archivo donde será grabado el objeto
     */
    @Override
    public void grabar(RandomAccessFile file) {
        try {
            file.writeInt(dni);
            Registro.writeString(file,aNom , 50);
            Registro.writeString(file,T_Ins, 1);
            file.writeInt(codSuc);
            file.writeFloat(monto);
        } catch (IOException e) {
            System.out.println("Error al grabar el registro: " + e.getMessage());
            System.exit(1);
        }
    }

    /**
     * Indica cómo leer un objeto. Pedido por Grabable.
     *
     * @param file el archivo donde se hará la lectura
     */
    @Override
    public void leer(RandomAccessFile file) {
        try {
            dni = file.readInt();
            aNom = Registro.readString(file, 50).trim();
            T_Ins = file.readLine();
            codSuc = file.readInt();
            monto = file.readFloat();
        } catch (IOException e) {
            System.out.println("Error al leer el registro: " + e.getMessage());
            System.exit(1);
        }
    }

    /**
     * Redefinición del heredado desde Object. Considera que dos Articulos son
     * iguales si sus códigos lo son
     *
     * @param x el objeto contra el cual se compara
     * @return true si los códigos son iguales, false en caso contrario
     */
    @Override
    public boolean equals(Object x) {
        if (x == null) {
            return false;
        }

        Inscripto file = (Inscripto) x;
        return (codSuc == file.codSuc);
    }

    /**
     * Redefinición del heredado desde Object. La convención es si equals() dice
     * que dos objetos son iguales, entonces hashCode() debería retornar el
     * mismo valor para ambos.
     *
     * @return el hashCode del Articulo. Se eligió el código para ese valor.
     */
    @Override
    public int hashCode() {
        return codSuc;
    }

    /**
     * Prints the attributes in a table format using String.format()
     */
    @Override
    public void mostrarRegistro() {
        // https://www.javatpoint.com/java-string-format
        // Los numeros entre el % y la mascara de tipo indican los caracteres que ocupa el dato en la salida
        // En el caso del float, el que esta antes del punto indica la cantidad total de digitos del float
        // y el que esta despues del punto, cuantos de esos digitos van a ser decimales
        System.out.println(String.format("| %6d | %-50s | %10d | $%8.2f |", dni, aNom, codSuc, monto));
    }

    @Override
    public void cargarDatos() {
        do {
            System.out.print("Nombre y Apellido--> ");
            aNom = Consola.readLine();
        } while (aNom.equals(""));
        do {
        System.out.print("Codigo de sucursal--> ");
        codSuc = Consola.readInt();
        } while (codSuc < 0);
        do {
            System.out.printf("Tipo de inscripcion L(online) S(sucursal)");
            T_Ins = Consola.readLine();
        } while (T_Ins.toLowerCase() == "l" || T_Ins.toLowerCase() == "s");
        do {
        System.out.print("Monto--> ");
        monto = Consola.readFloat();
        } while (monto <= 0);
    }
}