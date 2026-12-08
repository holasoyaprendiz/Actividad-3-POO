/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.excepciones2;

/**
 *
 * @author Usuario
 */
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class Excepciones2 extends JFrame {

    private final JTextField txtNombre;
    private final JTextField txtApellidos;
    private final JTextField txtEdad;
    private final JTextArea areaSalida;

    public Excepciones2() {
        super("Excepciones2");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(680, 480);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel panelFormulario = new JPanel(new GridLayout(3, 2, 8, 8));
        panelFormulario.add(new JLabel("Nombre del vendedor:"));
        txtNombre = new JTextField();
        panelFormulario.add(txtNombre);

        panelFormulario.add(new JLabel("Apellidos del vendedor:"));
        txtApellidos = new JTextField();
        panelFormulario.add(txtApellidos);

        panelFormulario.add(new JLabel("Edad del vendedor:"));
        txtEdad = new JTextField();
        panelFormulario.add(txtEdad);

        areaSalida = new JTextArea();
        areaSalida.setEditable(false);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 8));
        JButton btnValidarVendedor = new JButton("Validar Vendedor (Ej. 6.5)");
        JButton btnPropuestoConstructor = new JButton("Propuesto: Constructor");
        JButton btnPropuestoAscii = new JButton("Propuesto: Tabla ASCII");

        btnValidarVendedor.addActionListener(e -> ejecutarEjercicioVendedor());
        btnPropuestoConstructor.addActionListener(e -> ejecutarPropuestoConstructor());
        btnPropuestoAscii.addActionListener(e -> ejecutarPropuestoAscii());

        panelBotones.add(btnValidarVendedor);
        panelBotones.add(btnPropuestoConstructor);
        panelBotones.add(btnPropuestoAscii);

        add(panelFormulario, BorderLayout.NORTH);
        add(new JScrollPane(areaSalida), BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }

    private void ejecutarEjercicioVendedor() {
        try {
            String nombre = txtNombre.getText().trim();
            String apellidos = txtApellidos.getText().trim();
            int edad = Integer.parseInt(txtEdad.getText().trim());

            Vendedor vendedor = new Vendedor(nombre, apellidos);
            vendedor.verificarEdad(edad);
            areaSalida.append("--- Vendedor registrado correctamente ---\n");
            areaSalida.append(vendedor.obtenerTexto() + "\n\n");
        } catch (NumberFormatException ex) {
            areaSalida.append("Error: La edad debe ser un número entero válido.\n\n");
            JOptionPane.showMessageDialog(this, "La edad debe ser un número entero válido.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            areaSalida.append("Excepción IllegalArgumentException: " + ex.getMessage() + "\n\n");
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Excepción de argumento ilegal", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void ejecutarPropuestoConstructor() {
        areaSalida.append("--- Propuesto: Excepción desde Constructor ---\n");
        try {
            RecursoConError r1 = new RecursoConError("");
            areaSalida.append("Creado: " + r1 + "\n");
            RecursoConError r2 = new RecursoConError(null);
            areaSalida.append("Creado: " + r2 + "\n");
        } catch (IllegalArgumentException ex) {
            areaSalida.append("Capturada en controlador: " + ex.getMessage() + "\n\n");
        }
    }

    private void ejecutarPropuestoAscii() {
        areaSalida.append("--- Propuesto: Tabla ASCII con Excepciones ---\n");
        TablaASCII tabla = new TablaASCII();
        tabla.set("A", 65);
        tabla.set("Z", 90);

        try {
            areaSalida.append("Valor de 'A': " + tabla.get("A") + "\n");
            areaSalida.append("Buscando símbolo inexistente '?': " + tabla.get("?") + "\n");
        } catch (IllegalArgumentException ex) {
            areaSalida.append("Excepción en TablaASCII: " + ex.getMessage() + "\n");
        }

        try {
            tabla.set(null, 0);
        } catch (NullPointerException ex) {
            areaSalida.append("Excepción de parámetro nulo: " + ex.getMessage() + "\n\n");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Excepciones2().setVisible(true));
    }
}

class Vendedor {
    private final String nombre;
    private final String apellidos;
    private int edad;

    Vendedor(String nombre, String apellidos) {
        this.nombre = nombre;
        this.apellidos = apellidos;
    }

    void verificarEdad(int edad) {
        if (edad < 18) {
            throw new IllegalArgumentException("El vendedor debe ser mayor de 18 años.");
        } else if (edad >= 0 && edad <= 120) {
            this.edad = edad;
        } else {
            throw new IllegalArgumentException("La edad no puede ser negativa ni mayor a 120.");
        }
    }

    String obtenerTexto() {
        return "Nombre del vendedor = " + nombre
                + "\nApellidos del vendedor = " + apellidos
                + "\nEdad del vendedor = " + edad;
    }

    void imprimir() {
        System.out.println(obtenerTexto());
    }
}

class RecursoConError {
    private final String etiqueta;

    RecursoConError(String etiqueta) {
        if (etiqueta == null) {
            throw new IllegalArgumentException("El constructor no acepta valores nulos.");
        }
        if (etiqueta.isBlank()) {
            throw new IllegalArgumentException("El constructor no acepta cadenas vacías.");
        }
        this.etiqueta = etiqueta;
    }

    @Override
    public String toString() {
        return "RecursoConError{etiqueta='" + etiqueta + "'}";
    }
}

class TablaASCII {
    private final Map<String, Integer> mapa = new HashMap<>();

    int get(String simbolo) {
        if (simbolo == null) {
            throw new NullPointerException("El símbolo no puede ser nulo.");
        }
        if (!mapa.containsKey(simbolo)) {
            throw new IllegalArgumentException("El símbolo '" + simbolo + "' no existe en la tabla.");
        }
        return mapa.get(simbolo);
    }

    void set(String simbolo, int numero) {
        if (simbolo == null) {
            throw new NullPointerException("No se puede asociar un número a un símbolo nulo.");
        }
        mapa.put(simbolo, numero);
    }
}
