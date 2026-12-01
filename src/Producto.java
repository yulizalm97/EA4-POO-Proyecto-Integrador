// Se crea la clase "Producto", es  abstracta porque un "Producto" genérico no existe en la realidad. 

public abstract class Producto {
    
// Atributos privados para encapsular la información.
    private String nombre;
    private double precio;

// Constructor

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

// Métodos Getters para leer los atributos privados de forma segura.

    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }

// Este método es abstracto porque cada producto describe sus detalles de forma distinta.

    public abstract String descripcion();
}