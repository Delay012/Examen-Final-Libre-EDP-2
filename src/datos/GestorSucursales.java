package datos;

import entradaDatos.Consola;
import persistencia.Archivo;
import persistencia.Registro;

import java.io.IOException;
import java.sql.SQLOutput;

public class GestorSucursales {

    private static Registro regSucursal;
    private static Archivo arSucursal;

    private static Sucursal sucursal;


    public GestorSucursales() throws ClassNotFoundException {
        try {
            sucursal = new Sucursal();
            arSucursal = new Archivo("Sucursal.DAT", new Sucursal());
            regSucursal = new Registro(sucursal, 0);
        } catch (ClassNotFoundException e ) {
            System.out.println("Error al crear el archivo" + e.getMessage());
            System.exit(1);
        }
    }

    public void menu() {
        int op;

        crearArchivoSucursales();
        do {
            System.out.println("GESTOR DE SUCURSALES");
            System.out.println("------------------");
            System.out.println("1. Alta de Sucursal");
            System.out.println("0. Salir");
            op = Consola.readInt();
            switch (op) {
                case 1:
                    altaSucursal();
                    break;
            }
        } while (op != 0);


    }


    private void crearArchivoSucursales() {
        try {
            arSucursal.abrirParaLeerEscribir();
            if (arSucursal.getMaestro().length() == 0) {
                arSucursal.crearArchivoVacio(regSucursal);
                System.out.println("Archivo de proyectos generado correctamente.");
            }
        } catch (IOException e) {
            System.out.println("Error al crear los descriptores de archivos: " + e.getMessage());
            System.exit(1);
        }
        arSucursal.cerrarArchivo();
    }

    public int cantRegActivosProy() {
        arSucursal.abrirParaLectura();
        int cant = 0;
        while (!arSucursal.eof()) {
            Registro reg = arSucursal.leerRegistro();
            if (reg.getActivo()) {
                cant++;
            }
        }
        arSucursal.cerrarArchivo();
        return cant;
    }

    public void altaSucursal() {
        System.out.println("Ingrese los datos del proyecto:");
        regSucursal = leerSucursal();

        if (!existeClaveSucursal(regSucursal.getNroOrden())){
        arSucursal.cargarUnRegistro(regSucursal);
        }
        else {
            System.out.println("Ya existe un inscripto con ese código de sucursal.");
        }
    }

    private boolean existeClaveSucursal(int idProyecto) {
        boolean existe = false;
        arSucursal.abrirParaLectura();
        while (!arSucursal.eof() && !existe) {
            Registro aux = arSucursal.leerRegistro();
            if (aux != null && aux.getActivo() && aux.getNroOrden() == idProyecto) {
                existe = true;
            }
        }
        arSucursal.cerrarArchivo();
        return existe;
    }

    private Registro leerSucursal() {
        Registro aux = new Registro();
        sucursal.cargarDatos();
        aux.cargarNroOrden(sucursal.getCodSuc());
        aux.setDatos(sucursal);
        aux.setActivo(true);
        return aux;
    }

    public Archivo retornarArchivoSucursal() {
        return arSucursal;
    }
}


