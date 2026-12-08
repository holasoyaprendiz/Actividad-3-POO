/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.excepciones4;

/**
 *
 * @author Usuario
 */


import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class Excepciones4 extends JFrame {

    private final JTextField txtNombreEquipo;
    private final JTextField txtUniversidad;
    private final JTextField txtLenguaje;
    private final JTextField txtNombreIntegrante;
    private final JTextField txtApellidosIntegrante;
    private final JPasswordField txtPassword;
    private final JPasswordField txtConfirmarPassword;
    private final JTextArea areaSalida;

    private EquipoMaratonProgramacion equipoActual;

    public Excepciones4() {
        super("Excepciones4");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(820, 620);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel panelEntradas = new JPanel(new GridLayout(7, 2, 6, 6));

        panelEntradas.add(new JLabel("Nombre del equipo:"));
        txtNombreEquipo = new JTextField();
        panelEntradas.add(txtNombreEquipo);

        panelEntradas.add(new JLabel("Universidad:"));
        txtUniversidad = new JTextField();
        panelEntradas.add(txtUniversidad);

        panelEntradas.add(new JLabel("Lenguaje de programación:"));
        txtLenguaje = new JTextField();
        panelEntradas.add(txtLenguaje);

        panelEntradas.add(new JLabel("Nombre del integrante (máx. 3):"));
        txtNombreIntegrante = new JTextField();
        panelEntradas.add(txtNombreIntegrante);

        panelEntradas.add(new JLabel("Apellidos del integrante:"));
        txtApellidosIntegrante = new JTextField();
        panelEntradas.add(txtApellidosIntegrante);

        panelEntradas.add(new JLabel("Contraseña (propuesto):"));
        txtPassword = new JPasswordField();
        panelEntradas.add(txtPassword);

        panelEntradas.add(new JLabel("Confirmar contraseña:"));
        txtConfirmarPassword = new JPasswordField();
        panelEntradas.add(txtConfirmarPassword);

        areaSalida = new JTextArea();
        areaSalida.setEditable(false);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 8));
        JButton btnCrearEquipo = new JButton("Crear / Reiniciar Equipo");
        JButton btnAgregarIntegrante = new JButton("Agregar Integrante (Ej. 6.7)");
        JButton btnValidarPassword = new JButton("Validar Contraseña");

        btnCrearEquipo.addActionListener(e -> crearEquipo());
        btnAgregarIntegrante.addActionListener(e -> agregarIntegrante());
        btnValidarPassword.addActionListener(e -> validarPassword());

        panelBotones.add(btnCrearEquipo);
        panelBotones.add(btnAgregarIntegrante);
        panelBotones.add(btnValidarPassword);

        add(panelEntradas, BorderLayout.NORTH);
        add(new JScrollPane(areaSalida), BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }

    private void crearEquipo() {
        try {
            String nombreEq = txtNombreEquipo.getText().trim();
            String univ = txtUniversidad.getText().trim();
            String lang = txtLenguaje.getText().trim();

            EquipoMaratonProgramacion.validarCampo(nombreEq);
            EquipoMaratonProgramacion.validarCampo(univ);
            EquipoMaratonProgramacion.validarCampo(lang);

            equipoActual = new EquipoMaratonProgramacion(nombreEq, univ, lang);
            areaSalida.append("=== Equipo creado ===\n" + equipoActual.resumenEquipo() + "\n\n");
        } catch (Exception ex) {
            areaSalida.append("Excepción al crear equipo: " + ex.getMessage() + "\n\n");
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error de validación", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void agregarIntegrante() {
        try {
            if (equipoActual == null) {
                crearEquipo();
                if (equipoActual == null) {
                    return;
                }
            }
            String nombreInt = txtNombreIntegrante.getText().trim();
            String apellidosInt = txtApellidosIntegrante.getText().trim();

            EquipoMaratonProgramacion.validarCampo(nombreInt);
            EquipoMaratonProgramacion.validarCampo(apellidosInt);

            Programador prog = new Programador(nombreInt, apellidosInt);
            equipoActual.añadir(prog);

            areaSalida.append("Integrante añadido (" + equipoActual.getTamañoEquipo() + "/3): " + prog + "\n");
            if (equipoActual.estáLleno()) {
                areaSalida.append("El equipo ya está completo (3/3 integrantes).\n");
            }
            areaSalida.append("\n");
            txtNombreIntegrante.setText("");
            txtApellidosIntegrante.setText("");
        } catch (Exception ex) {
            areaSalida.append("Excepción al agregar integrante: " + ex.getMessage() + "\n\n");
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Excepción", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void validarPassword() {
        try {
            String p1 = new String(txtPassword.getPassword());
            String p2 = new String(txtConfirmarPassword.getPassword());
            ValidadorPassword.validar(p1, p2);
            areaSalida.append("Contraseña válida y confirmada correctamente.\n\n");
            JOptionPane.showMessageDialog(this, "Contraseña válida y confirmada.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            areaSalida.append("Excepción en contraseña: " + ex.getMessage() + "\n\n");
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Contraseña inválida", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Excepciones4().setVisible(true));
    }
}

class Programador {
    String nombre;
    String apellidos;

    Programador(String nombre, String apellidos) {
        this.nombre = nombre;
        this.apellidos = apellidos;
    }

    @Override
    public String toString() {
        return nombre + " " + apellidos;
    }
}

class EquipoMaratonProgramacion {
    String nombreEquipo;
    String universidad;
    String lenguajeProgramación;
    Programador[] programadores;
    int tamañoEquipo;

    EquipoMaratonProgramacion(String nombreEquipo, String universidad, String lenguajeProgramación) {
        this.nombreEquipo = nombreEquipo;
        this.universidad = universidad;
        this.lenguajeProgramación = lenguajeProgramación;
        this.tamañoEquipo = 0;
        this.programadores = new Programador[3];
    }

    boolean estáLleno() {
        return tamañoEquipo == programadores.length;
    }

    void añadir(Programador programador) throws Exception {
        if (estáLleno()) {
            throw new Exception("El equipo está completo. No se pudo agregar programador.");
        }
        programadores[tamañoEquipo] = programador;
        tamañoEquipo++;
    }

    static void validarCampo(String campo) throws Exception {
        if (campo == null || campo.isEmpty()) {
            throw new Exception("El campo no puede estar vacío.");
        }
        for (int j = 0; j < campo.length(); j++) {
            char c = campo.charAt(j);
            if (Character.isDigit(c)) {
                throw new Exception("El nombre no puede tener dígitos.");
            }
        }
        if (campo.length() > 20) {
            throw new Exception("La longitud no debe ser superior a 20 caracteres.");
        }
    }

    int getTamañoEquipo() {
        return tamañoEquipo;
    }

    String resumenEquipo() {
        return "Equipo: " + nombreEquipo + " | Universidad: " + universidad + " | Lenguaje: " + lenguajeProgramación;
    }
}

class ValidadorPassword {
    static void validar(String password, String confirmacion) throws Exception {
        if (password == null || confirmacion == null) {
            throw new Exception("La contraseña no puede ser nula.");
        }
        if (password.length() < 8) {
            throw new Exception("La contraseña debe tener mínimo 8 caracteres.");
        }
        boolean tieneMayuscula = false;
        boolean tieneNumero = false;
        boolean tieneEspecial = false;

        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            if (Character.isWhitespace(c)) {
                throw new Exception("La contraseña no debe tener espacios en blanco.");
            }
            if (Character.isUpperCase(c)) {
                tieneMayuscula = true;
            } else if (Character.isDigit(c)) {
                tieneNumero = true;
            } else if (!Character.isLetter(c)) {
                tieneEspecial = true;
            }
        }

        if (!tieneMayuscula) {
            throw new Exception("La contraseña debe tener al menos un carácter en mayúscula.");
        }
        if (!tieneNumero) {
            throw new Exception("La contraseña debe tener al menos un número.");
        }
        if (!tieneEspecial) {
            throw new Exception("La contraseña debe tener al menos un carácter especial.");
        }
        if (!password.equals(confirmacion)) {
            throw new Exception("Las dos contraseñas no son iguales.");
        }
    }
}