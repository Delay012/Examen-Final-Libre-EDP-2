package principal;

import persistencia.*;
import datos.*;
import entradaDatos.*;
import java.util.Scanner;

public class Principal {
    private static Archivo m2;

    /**
     * Muestra el contenido de un archivo (incluidos los registros marcados como
     * borrados) es de utilidad para verificar el contenido del archivo a medida
     * que vamos avanzando en la resolución de modo de controlar como estan
     * cargados los registros incluyendo los vacios o los borrados
     */
    public static void mostrarTodo() {

        Registro reg;
        m2.abrirParaLeerEscribir();
        m2.irPrincipioArchivo();
        while (!m2.eof()) {
            reg = m2.leerRegistro();
            reg.mostrarRegistro();
        }
        m2.cerrarArchivo();
    }
    
    public static void listar() {
        System.out.println("-".repeat(88)); // Se puede llamar a un metodo sobre el string ya que es un objeto
        System.out.println("| Codigo | Descripcion\t\t\t\t\t      | Cod. Rubro | Precio    |");
        System.out.println("-".repeat(88));
        m2.abrirParaLectura();
        m2.irPrincipioArchivo();
        while (!m2.eof()) {
            Registro reg = m2.leerRegistro();
            if (reg.getActivo()) {
                reg.mostrarRegistro(); // La clase Articulo se encarga de dar el formato de cada articulo
            }
        }
        m2.cerrarArchivo();
        System.out.println("-".repeat(88));
        Consola.pausa();
    }

    /**
     * Carga un registro de Articulo por teclado
     */
    public static Registro leerArticulo() {
        Articulo art = new Articulo();
        art.cargarDatos();
        Registro reg = new Registro(art, art.getCodigo());
        return reg;
    }

    public static void cargarArticulos() {
        m2.abrirParaLeerEscribir();
        try {
            do {
                Registro reg = leerArticulo();
                m2.cargarUnRegistro(reg);
            } while (Consola.deseaContinuar());
        } catch (Exception e) {
            System.out.println("Error al cargar el archivo: " + e.getMessage());
            System.exit(1);
        }
        m2.cerrarArchivo();
    }

    public static void bajaArticulos() {
        Registro reg = new Registro();
        System.out.print("Numero de orden--> ");
        reg.cargarNroOrden();
        m2.bajaRegistro(reg);
    }

    public static void main(String[] args) {
        try {
            m2 = new Archivo("Articulos.dat", new Articulo());
        } catch (ClassNotFoundException e) {
            System.out.println("Error al crear los descriptores de archivos: " + e.getMessage());
            System.exit(1);
        }

        int op;
        Registro reg;

        do {
            System.out.println("----------------------------------------------------");
            System.out.println("MENU PRINCIPAL");
            System.out.println("----------------------------------------------------");
            System.out.println("1. Alta de articulos");
            System.out.println("2. Baja de articulos (lógica)");
            System.out.println("3. Modificacion de articulo");
            System.out.println("4. Listar articulos activos");
            System.out.println("0. Salir");
            System.out.print("--> ");
            op = Consola.readInt();
            switch (op) {
                case 1:
                    cargarArticulos();
                    break;
                case 2:
                    bajaArticulos();
                    break;
                case 3:
                    System.out.println("Ingrese el artículo a modificar: ");
                    reg = new Registro();
                    reg.cargarNroOrden();
                    m2.modificarRegistro(reg); // Evitamos usar reg que ya está vinculado al archivo
                    break;
                case 4:
                    System.out.println("Se muestra el archivo de Articulos (sin incluir 'borrados')...");
                    listar();
                    break;
            }
        } while (op != 0);
    }
}