// Se crea la clase "Comida" que también es hereada de la clase Producto.
public class Comida extends Producto {
    
// Constructor que llama a los datos base del producto.

    public Comida(String nombre, double precio) {
        super(nombre, precio);
      
    }

    @Override
    public String descripcion() {
        return "Comida: " + getNombre() + " $" + getPrecio();
    }
}