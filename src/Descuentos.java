// Se crea la clase Descuentos, que contiene las reglas de negocio en formato Lambda.
public class Descuentos {

// Si el total es mayor a 10, multiplica por 0.85 (aplica 15% off).
    public static final ReglaDescuento MAYOR_A_10 = total -> total > 10 ? total * 0.85 : total;
    
}