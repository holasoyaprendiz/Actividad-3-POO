/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.excepciones5;

/**
 *
 * @author Usuario
 */



import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class Excepciones5 extends JFrame {

    private final JTextField txtRutaArchivo;
    private final JTextArea areaSalida;

    public Excepciones5() {
        super("Excepciones5");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(760, 520);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        areaSalida = new JTextArea();
        areaSalida.setEditable(false);

        JPanel panelSuperior = new JPanel(new GridLayout(2, 1, 6, 6));

        JPanel panelRuta = new JPanel(new BorderLayout(6, 6));
        panelRuta.add(new JLabel("Ruta o nombre del archivo (.txt):"), BorderLayout.WEST);
        txtRutaArchivo = new JTextField("C:/prueba.txt");
        panelRuta.add(txtRutaArchivo, BorderLayout.CENTER);

        JButton btnBuscar = new JButton("Examinar...");
        btnBuscar.addActionListener(e -> seleccionarArchivo());
        panelRuta.add(btnBuscar, BorderLayout.EAST);

        panelSuperior.add(panelRuta);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 6));
        JButton btnLeerNormal = new JButton("Leer Archivo (Ej. 6.8)");
        JButton btnLeerMayusculas = new JButton("Leer en Mayúsculas (Propuesto)");
        JButton btnLimpiar = new JButton("Limpiar");

        btnLeerNormal.addActionListener(e -> leerArchivo(false));
        btnLeerMayusculas.addActionListener(e -> leerArchivo(true));
        btnLimpiar.addActionListener(e -> areaSalida.setText(""));

        panelBotones.add(btnLeerNormal);
        panelBotones.add(btnLeerMayusculas);
        panelBotones.add(btnLimpiar);
        panelSuperior.add(panelBotones);

        add(panelSuperior, BorderLayout.NORTH);
        add(new JScrollPane(areaSalida), BorderLayout.CENTER);
    }

    private void seleccionarArchivo() {
        JFileChooser selector = new JFileChooser();
        int opcion = selector.showOpenDialog(this);
        if (opcion == JFileChooser.APPROVE_OPTION && selector.getSelectedFile() != null) {
            txtRutaArchivo.setText(selector.getSelectedFile().getAbsolutePath());
        }
    }

    private void leerArchivo(boolean convertirMayusculas) {
        String nombreArchivo = txtRutaArchivo.getText().trim();
        if (nombreArchivo.isEmpty()) {
            areaSalida.append("Error: Debe ingresar el nombre o ruta del archivo.\n\n");
            JOptionPane.showMessageDialog(this, "Debe ingresar el nombre o ruta del archivo.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        FileInputStream archivo = null;
        InputStreamReader conversor = null;
        BufferedReader filtro = null;

        try {
            archivo = new FileInputStream(nombreArchivo);
            conversor = new InputStreamReader(archivo);
            filtro = new BufferedReader(conversor);

            areaSalida.append(convertirMayusculas
                    ? "=== Contenido en MAYÚSCULAS (" + nombreArchivo + ") ===\n"
                    : "=== Contenido del archivo (" + nombreArchivo + ") ===\n");

            String linea = filtro.readLine();
            while (linea != null) {
                areaSalida.append((convertirMayusculas ? linea.toUpperCase() : linea) + "\n");
                linea = filtro.readLine();
            }
            areaSalida.append("\n");
            filtro.close();
        } catch (IOException e) {
            areaSalida.append("No se pudo leer el archivo (" + nombreArchivo + "): " + e.getMessage() + "\n\n");
            JOptionPane.showMessageDialog(this, "No se pudo leer el archivo.", "Error de E/S (IOException)", JOptionPane.ERROR_MESSAGE);
        } finally {
            try {
                if (filtro != null) {
                    filtro.close();
                }
            } catch (IOException ignored) {
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Excepciones5().setVisible(true));
    }
}