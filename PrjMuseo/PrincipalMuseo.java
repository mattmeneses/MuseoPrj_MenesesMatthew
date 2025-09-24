/**
 * Clase principal que ejecuta el programa del sistema del museo.
 * 
 * <p>En este método {@code main} se crean varias instancias de
 * {@link Persona}, {@link BoletoMuseo} y {@link VentaDelDia}.
 * Posteriormente, se asignan boletos a las personas, se registran las
 * ventas del día y se muestra en consola un reporte detallado de las
 * operaciones realizadas.</p>
 */
public class PrincipalMuseo { 
    
    /**
     * Punto de entrada del programa.
     * 
     * <p>Este método crea tres personas y tres boletos con distintos precios.
     * Cada persona recibe un boleto, los boletos se registran en una venta del día
     * y se imprime en consola el detalle de cada objeto y del total de la venta.</p>
     *
     * @param args los argumentos de la línea de comandos (no se utilizan en este programa)
     */
    public static void main(String[] args) { 
        Persona a, b, c; 
        a = new Persona("Nicolás Maduro", "666-6"); 
        b = new Persona("Donald Trump", "333-3"); 
        c = new Persona("Claudia Sheinbaum", "777-7");
        
        BoletoMuseo b1, b2, b3; 
        b1 = new BoletoMuseo(4500.0); 
        b2 = new BoletoMuseo(6000.0); 
        b3 = new BoletoMuseo(5800.0); 
        
        VentaDelDia vd; 
        vd = new VentaDelDia();
        
        a.asignarBoleto(b1); 
        System.out.println("Detalle del primer objeto Persona: " + a.toString());
        
        vd.registrarVentaBoleto(b1);
        
        b.asignarBoleto(b2); 
        System.out.println("Detalle del segundo objeto Persona: " + b.toString()); 
        
        vd.registrarVentaBoleto(b2); 
        
        c.asignarBoleto(b3); 
        System.out.println("Detalle del tercer objeto Persona: " + c.toString());
        
        vd.registrarVentaBoleto(b3); 
        
        System.out.println("Contador global de boletos creados: " + BoletoMuseo.getContador()); 
        System.out.println("Detalle de la Venta Del Día: " + vd.toString());
    }
}
