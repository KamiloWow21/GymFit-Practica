package modelo;

import java.util.ArrayList;

/**
 * Clase contenedora del sistema: implemente aqui la logica.
 * Use ArrayList para guardar los objetos. Cree en el paquete modelo las demas clases que necesite.
 * NO cambie el nombre ni los parametros de estos metodos: el controlador los usa tal cual.
 */
public class Gimnasio {

    private ArrayList<Socio> socios;
    private ArrayList<ClaseGrupal> clases;

    public Gimnasio() {
        socios = new ArrayList<>();
        clases = new ArrayList<>();
    }
    
    private ClaseGrupal buscarCodigo(String codigo){
        for(ClaseGrupal cod: clases){
            if(cod.getCodigo().equalsIgnoreCase(codigo)){
                return cod;
            }
        }
        return null;
    }
    
    private Socio buscarDoc(String documento){
        for(Socio doc: socios){
            if(doc.getDocumento().equalsIgnoreCase(documento)){
                return doc;
            }
        }
        return null;
    }
    
    private int contarClasesInscritas(String documento) {
        int contador = 0;
        for (ClaseGrupal c : clases) {
            for (Socio s : c.getInscritos()) {
                if (s.getDocumento().equalsIgnoreCase(documento)) {
                    contador++;
                }
            }
        }
        return contador;
    }
    // RF1. Clases grupales - boton "Registrar clase"
    public String registrarClase(String codigo, String nombre, int cupo) {
        if(codigo.isEmpty() || nombre.isEmpty()){
            return "Error: Codigo y Nombre son obligatorios";
        }
        if(buscarCodigo(codigo) != null){
            return "Error: el Codigo ya existe";
        }
        if(cupo < 1 || cupo > 30){
            return "Error: el cupo debe ser entre 1 y 30";
        }
        ClaseGrupal nuevaClase = new ClaseGrupal(codigo, nombre, cupo);
        clases.add(nuevaClase);
        return "Clase " + codigo + " Registrada";
    }
    // RF1. Clases grupales - boton "Ver clases"
    public String verClases() {
    if (clases.isEmpty()) {
        return "No hay clases registradas";
    }

    String hoja = "";

    for (ClaseGrupal claseActual : clases) {
        // 1. Encabezado: codigo, nombre y (cuantos inscritos hay / cupo maximo)
        hoja += claseActual.getCodigo() + " - " + claseActual.getNombre()
              + " (" + claseActual.getInscritos().size() + "/" + claseActual.getCupo() + ")\n";

        // 2. Recorrido pequeno para los inscritos de ESTA clase
        hoja += "  Inscritos: ";
        if (claseActual.getInscritos().isEmpty()) {
            hoja += "Ninguno";
        } else {
            for (Socio s : claseActual.getInscritos()) {
                hoja += s.getNombre() + ", ";
            }
        }
        hoja += "\n";
        
        hoja += " Lista Espera:";
        if(claseActual.getListaEspera().isEmpty()) {
            hoja += "Ninguno";
        } else {
            for (Socio p: claseActual.getListaEspera()) {
                
            }
        }

        hoja += "\n"; // Espacio en blanco para separar la siguiente clase
    }

    return hoja; // SIEMPRE afuera del for
}
    // RF2. Inscribir socio - boton "Inscribir"
    public String inscribir(String documento, String nombre, String plan, String codigoClase) {
        if (documento.isEmpty() || nombre.isEmpty()) {
            return "ERROR: el documento y el nombre son obligatorios.";
        }

        ClaseGrupal claseActual = buscarCodigo(codigoClase);
        if (claseActual == null) {
            return "ERROR: la clase " + codigoClase + " no existe.";
        }

        Socio socioActual = buscarDoc(documento);

        if (socioActual != null) {
            // Reutiliza el socio existente, pero valida que el nombre coincida
            if (!socioActual.getNombre().equalsIgnoreCase(nombre)) {
                return "ERROR: el documento " + documento + " pertenece a " + socioActual.getNombre() + ".";
            }
            // No puede estar ya inscrito ni en espera en esa misma clase
            if (claseActual.getInscritos().contains(socioActual)) {
                return "ERROR: " + socioActual.getNombre() + " ya esta inscrito en " + claseActual.getCodigo() + ".";
            }
            if (claseActual.getListaEspera().contains(socioActual)) {
                return "ERROR: " + socioActual.getNombre() + " ya esta en lista de espera de " + claseActual.getCodigo() + ".";
            }
            // Limite de 2 clases inscritas para plan BASICO
            if (socioActual.getPlan().equalsIgnoreCase("BASICO")
                    && contarClasesInscritas(socioActual.getDocumento()) >= 2) {
                return "ERROR: " + socioActual.getNombre() + " tiene plan BASICO y ya tiene 2 clases inscritas.";
            }
        } else {
            // Socio nuevo: solo se crea despues de pasar las validaciones previas
            socioActual = new Socio(documento, nombre, plan);
            socios.add(socioActual);
        }

        // Inscribir si hay cupo, o enviar al final de la lista de espera
        if (claseActual.getInscritos().size() < claseActual.getCupo()) {
            claseActual.getInscritos().add(socioActual);
            int totalClases = contarClasesInscritas(socioActual.getDocumento());
            return socioActual.getNombre() + " inscrito en " + claseActual.getCodigo()
                 + " (" + claseActual.getInscritos().size() + "/" + claseActual.getCupo() + "). "
                 + "Total clases inscritas: " + totalClases + ".";
        } else {
            claseActual.getListaEspera().add(socioActual);
            int posicion = claseActual.getListaEspera().size();
            return "Clase " + claseActual.getCodigo() + " llena: " + socioActual.getNombre()
                 + " entra a lista de espera en posicion " + posicion + ".";
        }
    }
    // RF3. Cancelar inscripcion - boton "Cancelar inscripcion"
    public String cancelar(String documento, String codigoClase) {
        if (documento.isEmpty() || codigoClase.isEmpty()) {
            return "ERROR: el documento y el codigo de clase son obligatorios.";
        }

        ClaseGrupal claseActual = buscarCodigo(codigoClase);
        if (claseActual == null) {
            return "ERROR: la clase " + codigoClase + " no existe.";
        }

        Socio socioActual = buscarDoc(documento);
        if (socioActual == null) {
            return "ERROR: el socio con documento " + documento + " no existe.";
        }

        // Caso 1: estaba en lista de espera
        if (claseActual.getListaEspera().contains(socioActual)) {
            claseActual.getListaEspera().remove(socioActual);
            return socioActual.getNombre() + " sale de la lista de espera de " + claseActual.getCodigo() + ".";
        }

        // Caso 2: no estaba ni en espera ni inscrito
        if (!claseActual.getInscritos().contains(socioActual)) {
            return "ERROR: " + socioActual.getNombre() + " no esta en " + claseActual.getCodigo() + ".";
        }

        // Caso 3: estaba inscrito -> sale y se ofrece el cupo a la lista de espera en orden
        claseActual.getInscritos().remove(socioActual);
        String resultado = socioActual.getNombre() + " sale de " + claseActual.getCodigo() + ".";

        if (claseActual.getListaEspera().isEmpty()) {
            return resultado + " No habia socios en lista de espera.";
        }

        String saltados = "";
        Socio promovido = null;

        for (int i = 0; i < claseActual.getListaEspera().size(); i++) {
            Socio candidato = claseActual.getListaEspera().get(i);
            boolean esBasicoLleno = candidato.getPlan().equalsIgnoreCase("BASICO")
                    && contarClasesInscritas(candidato.getDocumento()) >= 2;

            if (esBasicoLleno) {
                if (!saltados.isEmpty()) {
                    saltados += ", ";
                }
                saltados += candidato.getNombre() + " (2 clases)";
            } else {
                promovido = claseActual.getListaEspera().remove(i);
                claseActual.getInscritos().add(promovido);
                break;
            }
        }

        if (!saltados.isEmpty()) {
            resultado += " Se salto a: " + saltados + ".";
        }

        if (promovido != null) {
            resultado += " " + promovido.getNombre() + " pasa a inscrito ("
                       + claseActual.getInscritos().size() + "/" + claseActual.getCupo() + ").";
        } else {
            resultado += " Nadie de la lista de espera pudo ocupar el cupo.";
        }

        return resultado;
    }
}
