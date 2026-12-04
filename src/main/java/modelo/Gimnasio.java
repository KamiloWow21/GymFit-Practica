package modelo;

import controlador.ClaseGrupal;
import controlador.Socio;
import java.util.ArrayList;

/**
 * Clase contenedora del sistema: implemente aqui la logica.
 * Use ArrayList para guardar los objetos. Cree en el paquete modelo las demas clases que necesite.
 * NO cambie el nombre ni los parametros de estos metodos: el controlador los usa tal cual.
 */
public class Gimnasio {

    private ArrayList<Socio> socios;
    private ArrayList<ClaseGrupal> clases;
    
    // RF1. Clases grupales - boton "Registrar clase"
    public String registrarClase(String codigo, String nombre, int cupo) {
        return "registrarClase: sin implementar";
    }
    // RF1. Clases grupales - boton "Ver clases"
    public String verClases() {
        return "verClases: sin implementar";
    }
    // RF2. Inscribir socio - boton "Inscribir"
    public String inscribir(String documento, String nombre, String plan, String codigoClase) {
        return "inscribir: sin implementar";
    }
    // RF3. Cancelar inscripcion - boton "Cancelar inscripcion"
    public String cancelar(String documento, String codigoClase) {
        return "cancelar: sin implementar";
    }
}