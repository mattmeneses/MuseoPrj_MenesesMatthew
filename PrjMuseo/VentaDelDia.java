import java.time.LocalDate; 
import java.time.format.DateTimeFormatter; 
import java.util.ArrayList; 
import java.util.List; 

/**
 * Representa las ventas de boletos realizadas en un día específico en el museo.
 * Permite registrar boletos vendidos, calcular el total de las ventas
 * y mostrar un detalle de la transacción del día.
 */
public class VentaDelDia { 
    private String fechaDeLaVenta; 
    private List<BoletoMuseo> boletosVendidos;  
    
    /**
     * Constructor por defecto. 
     * Inicializa la fecha de la venta con la fecha actual 
     * e instancia la lista de boletos vendidos.
     */
    public VentaDelDia () {
        fechaDeLaVenta = establecerFechaDeLaVenta();
        boletosVendidos = new ArrayList <>(); 
    }

    /**
     * Registra un boleto vendido en la lista de ventas del día.
     *
     * @param boleto el objeto {@link BoletoMuseo} que se desea registrar
     */
    public void registrarVentaBoleto (BoletoMuseo boleto) {
        boletosVendidos.add(boleto);
    }
    
    /**
     * Calcula el monto total de las ventas realizadas en el día,
     * sumando el precio de todos los boletos vendidos.
     *
     * @return el total de la venta del día en formato {@code double}
     */
    public double calcularTotalVentaDelDia() {
        double total = 0.0;
        for (BoletoMuseo b : boletosVendidos) {
            total += b.getPrecio();
        }
        return total;
    }
    
    /**
     * Establece la fecha de la venta del día usando el formato "yyyy-MM-dd".
     * Se obtiene automáticamente la fecha actual del sistema.
     *
     * @return la fecha actual como una cadena de texto
     */
    private String establecerFechaDeLaVenta() { 
        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd"); 
        return LocalDate.now().format(f); 
    } 
    
    /**
     * Devuelve una representación en cadena de la venta del día,
     * mostrando la fecha, la cantidad de boletos vendidos,
     * el detalle de cada boleto y el total recaudado.
     *
     * @return una descripción legible de la venta del día
     */
    @Override
    public String toString() { 
        String msg = "VentaDelDia\n"; 
        msg += "  Fecha: " + fechaDeLaVenta + "\n"; 
        msg += "  Cantidad de boletos: " + boletosVendidos.size() + "\n"; 
        msg += "  Detalle:\n"; 
        for (BoletoMuseo b : boletosVendidos) { 
            msg += "    - Boleto #" + b.getNumeroBoleto() + " | " + b.getPrecio() + "\n"; 
        } 
        msg += "  Total: " + calcularTotalVentaDelDia(); 
        return msg; 
    } 
}
