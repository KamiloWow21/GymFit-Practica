package controlador;

/**
 *
 * @author guerr
 */
public class Socio {
    private String documento;
    private String nombre;
    private String plan;

    public Socio(String documento, String nombre, String plan) {
        this.documento = documento;
        this.nombre = nombre;
        this.plan = plan;
    }

    public String getDocumento() {
        return documento;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPlan() {
        return plan;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPlan(String plan) {
        this.plan = plan;
    }
    
}
