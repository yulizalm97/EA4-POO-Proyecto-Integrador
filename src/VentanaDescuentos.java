import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class VentanaDescuentos extends JFrame implements ActionListener {

    // Componentes de la interfaz gráfica
    private JComboBox<String> tipoProducto;
    private JTextField nombreProducto;
    private JTextField monto;
    private JButton calcular;
    private JTextArea resultado;

    // Lógica de negocio desacoplada
    private CalculadoraDescuento calculadora;
    private ProbadorConexion probador;

    public VentanaDescuentos() {
        probador = new ProbadorConexion();
        // Inyección de la regla lambda definida en Descuentos.java 
        calculadora = new CalculadoraDescuento(Descuentos.MAYOR_A_10);

        construirInterfaz();
        verificarConexion();
    }

    private void construirInterfaz() {
        setTitle("Cafetería - Cálculo de Descuentos");
        setSize(520, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Panel superior con GridLayout para mantener ordenados los campos del producto
        JPanel panelSuperior = new JPanel(new GridLayout(5, 2, 8, 8));
        panelSuperior.setBorder(BorderFactory.createEmptyBorder(10, 15, 5, 15));

        panelSuperior.add(new JLabel("Tipo de producto:"));
        tipoProducto = new JComboBox<>(new String[]{"Bebida", "Comida"});
        panelSuperior.add(tipoProducto);

        panelSuperior.add(new JLabel("Nombre del producto:"));
        nombreProducto = new JTextField();
        panelSuperior.add(nombreProducto);

        panelSuperior.add(new JLabel("Monto total ($):"));
        monto = new JTextField();
        panelSuperior.add(monto);

        panelSuperior.add(new JLabel("")); // Espacio vacío para alinear el botón a la derecha
        calcular = new JButton("Calcular Descuento");
        calcular.addActionListener(this);
        panelSuperior.add(calcular);

        add(panelSuperior, BorderLayout.NORTH);

        // Área de texto central con scroll
        resultado = new JTextArea();
        resultado.setEditable(false);
        resultado.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(resultado);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(5, 15, 10, 15));
        add(scrollPane, BorderLayout.CENTER);
    }

    private void verificarConexion() {
        ResultadoConexion res = probador.probar("jdbc:sqlite:inventario.db", "", "");

        resultado.append("--- ESTADO DE LA CONEXIÓN ---\n");
        if (res.exito()) {
            resultado.append("✔ " + res.mensaje() + "\n\n");
        } else {
            resultado.append("❌ " + res.mensaje() + "\n\n");
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == calcular) {
            try {
                String nombreTexto = nombreProducto.getText().trim();
                String montoTexto = monto.getText().trim();

                // Validaciones de entrada 
                if (nombreTexto.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Por favor ingrese el nombre del producto.", "Dato requerido", JOptionPane.WARNING_MESSAGE);
                    return;
                }


                double montoIngresado = Double.parseDouble(montoTexto);
                if (montoIngresado <= 0) {
                    JOptionPane.showMessageDialog(this, "El monto debe ser mayor a 0.", "Monto inválido", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                // Instanciación polimórfica de Producto (Bebida o Comida)
                Producto productoSeleccionado;
                if ("Bebida".equals(tipoProducto.getSelectedItem())) {
                    productoSeleccionado = new Bebida(nombreTexto, montoIngresado);
                } else {
                    productoSeleccionado = new Comida(nombreTexto, montoIngresado);
                }

                // Aplicación de la regla lambda mediante la calculadora desacoplada
                double montoFinal = calculadora.calcular(productoSeleccionado.getPrecio());
                double ahorro = productoSeleccionado.getPrecio() - montoFinal;

                resultado.append("--- CÁLCULO DE DESCUENTO ---\n");
                resultado.append(productoSeleccionado.descripcion() + "\n");
                resultado.append("Monto original: $" + String.format("%.2f", productoSeleccionado.getPrecio()) + "\n");

                if (ahorro > 0) {
                    resultado.append("Descuento aplicado: $" + String.format("%.2f", ahorro) + "\n");
                } else {
                    resultado.append("Descuento aplicado: $0.00 (No aplica)\n");
                }

                resultado.append("Monto final a pagar: $" + String.format("%.2f", montoFinal) + "\n\n");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Ingrese un valor numérico válido en el monto.", "Error de formato", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}