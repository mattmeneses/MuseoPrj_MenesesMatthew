import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Representa un boleto emitido por el museo.
 * Cada boleto tiene un precio, un número único, y una fecha de emisión.
 * La numeración de los boletos es incremental gracias a un contador estático.
 */
public class BoletoMuseo {
    private double precio;
    private int numeroBoleto;
    private String fechaEmision;
    private static int contador = 0;
    
    /**
     * Constructor que crea un nuevo boleto con el precio indicado.
     * 
     * <p>El número del boleto se asigna automáticamente usando
     * un contador estático que se incrementa con cada emisión.</p>
     *
     * @param precio el precio del boleto
     */
    public BoletoMuseo(double precio) {
        this.precio = precio;
        contador++;
        this.numeroBoleto = contador;
        this.fechaEmision = establecerFechaEmisionBoleto();
    }
    
    /**
     * Establece la fecha de emisión del boleto usando el formato "yyyy-MM-dd".
     * La fecha corresponde al día actual del sistema.
     *
     * @return la fecha de emisión como una cadena de texto
     */
    private String establecerFechaEmisionBoleto() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return LocalDate.now().format(f);
    }
    
    /**
     * Devuelve la cantidad de boletos emitidos hasta el momento.
     *
     * @return el valor del contador estático
     */
    public static int getContador() {
        return contador;
    }
    
    /**
     * Devuelve el número único del boleto.
     *
     * @return el número de este boleto
     */
    public int getNumeroBoleto(){
        return numeroBoleto;
    }
    
    /**
     * Devuelve el precio del boleto.
     *
     * @return el precio en formato {@code double}
     */
    public double getPrecio() {
        return precio;
    }
    
    /**
     * Devuelve una representación en cadena del boleto,
     * mostrando su número, precio y fecha de emisión.
     *
     * @return una descripción legible del boleto
     */
    @Override
    public String toString () {
        String msg = "BoletoMuseo\n";
        msg += " Numero: " + numeroBoleto + "\n";
        msg += " Precio: " + precio + "\n";
        msg += " Fecha Emision: " + fechaEmision;
        return msg;
    }
}
