package controlador;

import java.util.ArrayList;

/**
 *
 * @author guerr
 */
public class ClaseGrupal {
    
    private String codigo;
    private String nombre;
    private int cupo;
    
    ArrayList<Socio> inscritos;
    ArrayList<Socio> listaEspera;

    public ClaseGrupal(String codigo, String nombre, int cupo) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.cupo = cupo;
        
        this.inscritos = new ArrayList<>();
        this.listaEspera = new ArrayList<>();
    }
    
}
