import javax.swing.SwingUtilities;

// Se crea la clase "App" que contiene el método main. 

public class App {
    
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            
// Se instancia la ventana y se hace visible.
            VentanaDescuentos ventana = new VentanaDescuentos();
            ventana.setVisible(true);
        });
    }
}