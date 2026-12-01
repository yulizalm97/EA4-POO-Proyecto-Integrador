// Se crea la clase "Bebida" que es heredada de la clase Producto, usando 'extends'.
public class Bebida extends Producto {

// Constructor que recibe los datos del padre y el suyo propio.

    public Bebida(String nombre, double precio) {
        
// "super" llama al constructor de la clase padre (Producto) para guardar el nombre y el precio.

        super(nombre, precio); 
    
    }
// Estamos sobreescribiendo el método abstracto del padre.
    @Override
    public String descripcion() {
        return "Bebida: " + getNombre() + " $" + getPrecio();
    }
}