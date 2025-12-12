package datos;

import Exceptions.ClaveDuplicadaException;
import Exceptions.SucursalInexistenteException;
import entradaDatos.Consola;
import persistencia.Archivo;
import persistencia.Registro;

import static principal.Principal.existeClaveEnRegistro;

public class GestorInscriptos {
    public Archivo arInscripto;


    public Archivo Archivo() {
        return arInscripto;
    }


    public GestorInscriptos() {
        try {
            this.arInscripto = new Archivo("Empleados.Dat", new Inscripto());
        } catch (ClassNotFoundException ex) {
            System.out.println(ex);
        }
    }


    public void menu(Archivo archivo) {

        int op;
        do {
            System.out.println("----------------------------------------------------");
            System.out.println("MENU PRINCIPAL");
            System.out.println("----------------------------------------------------");
            System.out.println("1. Alta de inscripto");
            System.out.println("2. Baja de inscripto");
            System.out.println("3. Actualización de montos");
            System.out.println("0. Salir");
            System.out.print("--> ");
            op = Consola.readInt();
            switch (op) {
                case 1:
                    altaInscripto(archivo);
                    break;
                case 2:
                    bajaInscripto();
                    break;
                case 3:
                    actualizarMonto();
                    break;
                case 4:
                    listar(archivo);
                    break;
            }
        } while (op != 0);
    }

    private void actualizarMonto() {

    }

    private void bajaInscripto() {

    }


    public int cantRegActivosProy() {
        arInscripto.abrirParaLectura();
        int cant = 0;
        while (!arInscripto.eof()) {
            Registro reg = arInscripto.leerRegistro();
            if (reg.getActivo()) {
                cant++;
            }
        }
        arInscripto.cerrarArchivo();
        return cant;
    }

    public void altaInscripto(Archivo archSurcursal) {

        System.out.println("Ingrese los datos del proyecto:");
            arInscripto.abrirParaLeerEscribir();
            do {
                try {
                    Registro regInscripto = leerInscripto();
                    Inscripto inscripto = (Inscripto) regInscripto.getDatos();

                    if (existeClaveEnRegistro(archSurcursal, inscripto.getCodSuc())) {
                        if (existeClaveEnRegistro(arInscripto, regInscripto.getNroOrden())) {
                            throw new ClaveDuplicadaException();
                        } else {
                            arInscripto.cargarUnRegistro(regInscripto);
                        }
                    } else{
                        throw new SucursalInexistenteException();
                    }
                } catch (ClaveDuplicadaException | SucursalInexistenteException e) {
                    throw new RuntimeException(e);
                }
            }   while (Consola.deseaContinuar());
                arInscripto.cerrarArchivo();
        }



    private boolean existeClaveInscripto(int idInscripto) {
        boolean existe = false;
        arInscripto.abrirParaLectura();
        while (!arInscripto.eof() && !existe) {
            Registro aux = arInscripto.leerRegistro();
            if (aux != null && aux.getActivo() && aux.getNroOrden() == idInscripto) {
                existe = true;
            }
        }
        arInscripto.cerrarArchivo();
        return existe;
    }


    private Registro leerInscripto() {
        Inscripto inscripto = new Inscripto();
        inscripto.cargarDatos();
        Registro aux = new Registro(inscripto, inscripto.getDni());
        return aux;
    }

    public static void listar(Archivo archSuc) {
        int contador = 0;
        int caracteres = 50; // Caracteres de la tabla. Cambiar para ajustar ancho de lineas
        System.out.println("-".repeat(caracteres)); // Se puede llamar a un metodo sobre el string ya que es un objeto
        System.out.println("| Codigo Sucursal | Denominacion\t\t\t\t\t ");
        System.out.println("-".repeat(caracteres));
        archSuc.abrirParaLectura();
        archSuc.irPrincipioArchivo();
        while (!archSuc.eof()) {
            Registro reg = archSuc.leerRegistro();
            if (reg.getActivo()) {
                reg.mostrarRegistro(); // La clase Articulo se encarga de dar el formato de cada articulo
                contador++;
            }
        }
        archSuc.cerrarArchivo();
        System.out.println("-".repeat(caracteres));
        System.out.print(String.format("| Cantidad: %6d", contador));
        System.out.print(" ".repeat(caracteres - 19));
        System.out.println("|");
        System.out.println("-".repeat(caracteres));
        Consola.pausa();
    }
}


