/**
 * Representa una persona que puede adquirir un boleto para el museo.
 * Contiene información básica como nombre, identificación
 * y el boleto asignado (si existe).
 */
public class Persona {
    private String nombre;
    private String identificacion;
    private BoletoMuseo miBoleto;
    
    /**
     * Constructor que crea una persona con nombre e identificación.
     *
     * @param nombre el nombre de la persona
     * @param ident la identificación de la persona
     */
    public Persona (String nombre, String ident) {
        this(nombre);
        identificacion = ident;
    }
    
    /**
     * Constructor que crea una persona únicamente con nombre.
     *
     * @param nombre el nombre de la persona
     */
    public Persona (String nombre) {
        this.nombre = nombre;
    }
    
    /**
     * Asigna o actualiza la identificación de la persona.
     *
     * @param pIdentificacion la nueva identificación
     */
    public void setidentificacion(String pIdentificacion) {
        identificacion = pIdentificacion;
    }
    
    /**
     * Asigna un boleto a la persona.
     *
     * @param pMiBoleto el objeto {@link BoletoMuseo} que se le asignará a la persona
     */
    public void asignarBoleto(BoletoMuseo pMiBoleto) {
        miBoleto = pMiBoleto;
    }
    
    /**
     * Consulta el número del boleto asignado a la persona.
     *
     * @return el número del boleto como {@code int}
     * @throws NullPointerException si la persona no tiene un boleto asignado
     */
    public int consultarMiNumeroDeBoleto() {
        return miBoleto.getNumeroBoleto();
    }
    
    /**
     * Devuelve una representación en cadena de la persona,
     * incluyendo su nombre, identificación y el boleto asignado (si lo tiene).
     *
     * @return una descripción legible de la persona
     */
    @Override
    public String toString() { 
        String msg = "Persona\n"; 
        msg += "  Nombre: " + nombre + "\n"; 
        msg += "  Identificacion: " + identificacion + "\n"; 
        if (miBoleto != null) { 
            msg += "  Boleto asignado: #" + miBoleto.getNumeroBoleto() + "\n"; 
        } else { 
            msg += "  Boleto asignado: (ninguno)\n"; 
        } 
        return msg; 
    } 
}
