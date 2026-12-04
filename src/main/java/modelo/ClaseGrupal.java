package modelo;

import modelo.Socio;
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
        
        inscritos = new ArrayList<>();
        listaEspera = new ArrayList<>();
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCupo() {
        return cupo;
    }

    public ArrayList<Socio> getInscritos() {
        return inscritos;
    }

    public ArrayList<Socio> getListaEspera() {
        return listaEspera;
    }

    @Override
    public String toString() {
        return "codigo=" + codigo + ", nombre=" + nombre + ", cupo=" + cupo + ", inscritos=" + inscritos + ", listaEspera=" + listaEspera + '}';
    }

    
    
}
