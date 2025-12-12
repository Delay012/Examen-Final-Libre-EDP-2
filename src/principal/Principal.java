package principal;

import persistencia.*;
import datos.*;
import entradaDatos.*;

public class Principal {
    public static GestorInscriptos gestorInscrip;
    public static GestorSucursales gestorSucursales;

    /**
     * Muestra el contenido de un archivo (incluidos los registros marcados como
     * borrados) es de utilidad para verificar el contenido del archivo a medida
     * que vamos avanzando en la resolución de modo de controlar como estan
     * cargados los registros incluyendo los vacios o los borrados
     */


    /**
     * Carga un registro de Articulo por teclado
     */


    public static void main(String[] args) throws ClassNotFoundException {
        GestorInscriptos GestorInscrip = new GestorInscriptos();
        GestorSucursales GestorSucur = new GestorSucursales();
        int op;
        Registro reg;

        do {
            System.out.println("----------------------------------------------------");
            System.out.println("MENU PRINCIPAL");
            System.out.println("----------------------------------------------------");
            System.out.println("1. Carga de Sucursal");
            System.out.println("2. Actualización de inscriptos");
            System.out.println("0. Salir");
            System.out.print("--> ");
            op = Consola.readInt();
            switch (op) {
                case 1:
                    GestorSucur.menu();
                    break;
                case 2:
                    GestorInscrip.menu(GestorSucur.retornarArchivoSucursal());
                    break;
            }
        } while (op != 0);
    }

    public static boolean existeClaveEnRegistro(Archivo archSuc, int x){
        boolean b = false;
        archSuc.abrirParaLectura();
        archSuc.buscarRegistro(x);
        if (archSuc.eof()){
            return b;
        }
        Registro reg = archSuc.leerRegistro();
        if (reg.getActivo()){
            b = true;
        }
        archSuc.cerrarArchivo();
        return b;

    }
}