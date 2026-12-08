/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.excepciones;

/**
 *
 * @author Usuario
 */

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

public class Excepciones extends JFrame {

    private final JTextArea areaSalida;

    public Excepciones() {
        super("Excepciones");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(620, 420);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        areaSalida = new JTextArea();
        areaSalida.setEditable(false);
        add(new JScrollPane(areaSalida), BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new GridLayout(1, 3, 8, 8));
        JButton btnEjemplo64 = new JButton("Ejecutar Ej. 6.4");
        JButton btnFueraLimite = new JButton("Fuera de Límite");
        JButton btnFormatoNum = new JButton("Formato Número");

        btnEjemplo64.addActionListener(e -> ejecutarEjemplo64());
        btnFueraLimite.addActionListener(e -> ejecutarFueraLimite());
        btnFormatoNum.addActionListener(e -> ejecutarFormatoNumero());

        panelBotones.add(btnEjemplo64);
        panelBotones.add(btnFueraLimite);
        panelBotones.add(btnFormatoNum);

        add(panelBotones, BorderLayout.SOUTH);
    }

    private void ejecutarEjemplo64() {
        areaSalida.append("--- Ejemplo 6.4 (PruebaExcepciones) ---\n");
        try {
            areaSalida.append("Ingresando al primer try\n");
            double cociente = 10000 / 0; // Lanza ArithmeticException
            areaSalida.append("Después de la división: " + cociente + "\n");
        } catch (ArithmeticException e) {
            areaSalida.append("División por cero\n");
        } finally {
            areaSalida.append("Ingresando al primer finally\n");
        }

        try {
            areaSalida.append("Ingresando al segundo try\n");
            Object objeto = null;
            objeto.toString(); // Lanza NullPointerException
            areaSalida.append("Imprimiendo objeto\n");
        } catch (ArithmeticException e) {
            areaSalida.append("División por cero\n");
        } catch (Exception e) {
            areaSalida.append("Ocurrió una excepción\n");
        } finally {
            areaSalida.append("Ingresando al segundo finally\n");
        }
        areaSalida.append("\n");
    }

    private void ejecutarFueraLimite() {
        areaSalida.append("--- Propuesto: Fuera de Límite ---\n");
        try {
            String texto = "Programación";
            char caracter = texto.charAt(14); // Lanza StringIndexOutOfBoundsException
            areaSalida.append(caracter + "\n");
        } catch (StringIndexOutOfBoundsException e) {
            areaSalida.append("Índice de string por fuera del límite\n");
        } finally {
            areaSalida.append("Ingresando al finally\n");
        }
        areaSalida.append("\n");
    }

    private void ejecutarFormatoNumero() {
        areaSalida.append("--- Propuesto: Formato de Número ---\n");
        try {
            int numero = Integer.parseInt("Número"); // Lanza NumberFormatException
            areaSalida.append(numero + "\n");
        } catch (NumberFormatException e) {
            areaSalida.append("Excepción de formato de número\n");
        } finally {
            areaSalida.append("Ingresando al finally\n");
        }
        areaSalida.append("\n");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Excepciones().setVisible(true));
    }
}