// Se crea la clase "CalculadoraDescuento".

public class CalculadoraDescuento {

    private ReglaDescuento regla;
// Agregamos la regla a través del constructor. 

    public CalculadoraDescuento(ReglaDescuento regla) {
        this.regla = regla;
    }
// Este método delega el trabajo a la regla. Es la única línea que hace la matemática.
    public double calcular(double monto) {
        return regla.aplicar(monto);
    }
}