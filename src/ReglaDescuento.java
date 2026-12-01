// Se crea la interfaz "ReglaDescuento".
@FunctionalInterface
public interface ReglaDescuento {
    
// Es el contrato: recibe un total y devuelve el nuevo total con el descuento aplicado.
    double aplicar(double total);
}