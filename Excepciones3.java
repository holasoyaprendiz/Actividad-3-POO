/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.excepciones3;

/**
 *
 * @author Usuario
 */

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.InputMismatchException;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class Excepciones3 extends JFrame {

    private final JTextField txtValorSimple;
    private final JTextField txtX1;
    private final JTextField txtY1;
    private final JTextField txtX2;
    private final JTextField txtY2;
    private final JTextField txtA;
    private final JTextField txtB;
    private final JTextField txtC;
    private final JTextField txtNumBase10;
    private final JTextField txtBaseDestino;
    private final JTextArea areaSalida;

    public Excepciones3() {
        super("Excepciones3");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(820, 620);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel panelEntradas = new JPanel(new GridLayout(5, 4, 6, 6));

        panelEntradas.add(new JLabel("Valor numérico (ln / sqrt):"));
        txtValorSimple = new JTextField();
        panelEntradas.add(txtValorSimple);
        panelEntradas.add(new JLabel(""));
        panelEntradas.add(new JLabel(""));

        panelEntradas.add(new JLabel("Punto 1 (x1, y1):"));
        txtX1 = new JTextField();
        panelEntradas.add(txtX1);
        txtY1 = new JTextField();
        panelEntradas.add(txtY1);

        panelEntradas.add(new JLabel("Punto 2 (x2, y2):"));
        txtX2 = new JTextField();
        panelEntradas.add(txtX2);
        txtY2 = new JTextField();
        panelEntradas.add(txtY2);

        panelEntradas.add(new JLabel("Cuadrática (a, b, c):"));
        txtA = new JTextField();
        panelEntradas.add(txtA);
        txtB = new JTextField();
        panelEntradas.add(txtB);
        txtC = new JTextField();
        panelEntradas.add(txtC);

        panelEntradas.add(new JLabel("Base 10 -> Base b:"));
        txtNumBase10 = new JTextField();
        panelEntradas.add(txtNumBase10);
        txtBaseDestino = new JTextField();
        panelEntradas.add(txtBaseDestino);
        panelEntradas.add(new JLabel(""));

        areaSalida = new JTextArea();
        areaSalida.setEditable(false);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 6, 6));
        JButton btnLogSqrt = new JButton("Ln y Raíz (Ej. 6.6)");
        JButton btnPendiente = new JButton("Pendiente");
        JButton btnPuntoMedio = new JButton("Punto Medio");
        JButton btnCuadratica = new JButton("Raíces Cuadrática");
        JButton btnBase = new JButton("Convertir Base");

        btnLogSqrt.addActionListener(e -> ejecutarLogYRaiz());
        btnPendiente.addActionListener(e -> ejecutarPendiente());
        btnPuntoMedio.addActionListener(e -> ejecutarPuntoMedio());
        btnCuadratica.addActionListener(e -> ejecutarCuadratica());
        btnBase.addActionListener(e -> ejecutarConversionBase());

        panelBotones.add(btnLogSqrt);
        panelBotones.add(btnPendiente);
        panelBotones.add(btnPuntoMedio);
        panelBotones.add(btnCuadratica);
        panelBotones.add(btnBase);

        add(panelEntradas, BorderLayout.NORTH);
        add(new JScrollPane(areaSalida), BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }

    public static void calcularLogaritmoNeperiano(double valor) {
        try {
            if (valor <= 0) {
                throw new ArithmeticException("El valor debe ser un número positivo para calcular el logaritmo");
            }
            double resultado = Math.log(valor);
            JOptionPane.showMessageDialog(null, "Logaritmo neperiano = " + resultado);
        } catch (ArithmeticException | InputMismatchException e) {
            JOptionPane.showMessageDialog(null,
                    "Error al calcular logaritmo: " + e.getMessage(),
                    "Excepción",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void calcularRaizCuadrada(double valor) {
        try {
            if (valor < 0) {
                throw new ArithmeticException("El valor debe ser un número positivo para calcular la raíz cuadrada");
            }
            double resultado = Math.sqrt(valor);
            JOptionPane.showMessageDialog(null, "Raíz cuadrada = " + resultado);
        } catch (ArithmeticException | InputMismatchException e) {
            JOptionPane.showMessageDialog(null,
                    "Error al calcular raíz cuadrada: " + e.getMessage(),
                    "Excepción",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public static double calcularPendiente(double x1, double y1, double x2, double y2) {
        double dx = x2 - x1;
        if (dx == 0) {
            throw new ArithmeticException("División por cero: x2 - x1 no puede ser cero (recta vertical).");
        }
        return (y2 - y1) / dx;
    }

    public static String calcularPuntoMedio(double x1, double y1, double x2, double y2) {
        double xm = (x1 + x2) / 2.0;
        double ym = (y1 + y2) / 2.0;
        return "(" + xm + ", " + ym + ")";
    }

    public static String calcularRaicesCuadratica(double a, double b, double c) {
        if (a == 0) {
            throw new IllegalArgumentException("El coeficiente 'a' no puede ser cero en una ecuación cuadrática.");
        }
        double discriminante = (b * b) - (4 * a * c);
        if (discriminante < 0) {
            throw new ArithmeticException("El discriminante es negativo; no existen raíces reales.");
        }
        double raizDisc = Math.sqrt(discriminante);
        double x1 = (-b + raizDisc) / (2 * a);
        double x2 = (-b - raizDisc) / (2 * a);
        return "x1 = " + x1 + ", x2 = " + x2;
    }

    public static String convertirBase(int numeroBase10, int baseDestino) {
        if (baseDestino < 2 || baseDestino > 36) {
            throw new IllegalArgumentException("La base destino debe estar entre 2 y 36.");
        }
        if (numeroBase10 < 0) {
            throw new ArithmeticException("Ingrese un número entero no negativo en base 10.");
        }
        return Integer.toString(numeroBase10, baseDestino).toUpperCase();
    }

    private void ejecutarLogYRaiz() {
        try {
            double valor = Double.parseDouble(txtValorSimple.getText().trim());
            areaSalida.append("--- Logaritmo y Raíz Cuadrada (valor = " + valor + ") ---\n");
            if (valor <= 0) {
                areaSalida.append("Excepción aritmética: El valor debe ser un número positivo para calcular el logaritmo.\n");
            } else {
                areaSalida.append("Logaritmo neperiano = " + Math.log(valor) + "\n");
            }
            if (valor < 0) {
                areaSalida.append("Excepción aritmética: El valor debe ser un número positivo para calcular la raíz cuadrada.\n\n");
            } else {
                areaSalida.append("Raíz cuadrada = " + Math.sqrt(valor) + "\n\n");
            }
            calcularLogaritmoNeperiano(valor);
            calcularRaizCuadrada(valor);
        } catch (NumberFormatException ex) {
            areaSalida.append("Excepción de formato/entrada: El valor ingresado debe ser numérico.\n\n");
            JOptionPane.showMessageDialog(this, "El valor ingresado debe ser numérico.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void ejecutarPendiente() {
        try {
            double x1 = Double.parseDouble(txtX1.getText().trim());
            double y1 = Double.parseDouble(txtY1.getText().trim());
            double x2 = Double.parseDouble(txtX2.getText().trim());
            double y2 = Double.parseDouble(txtY2.getText().trim());
            double m = calcularPendiente(x1, y1, x2, y2);
            areaSalida.append("Pendiente m = " + m + "\n\n");
        } catch (NumberFormatException ex) {
            areaSalida.append("Error: Coordenadas inválidas (deben ser numéricas).\n\n");
        } catch (ArithmeticException ex) {
            areaSalida.append("Excepción al calcular pendiente: " + ex.getMessage() + "\n\n");
        }
    }

    private void ejecutarPuntoMedio() {
        try {
            double x1 = Double.parseDouble(txtX1.getText().trim());
            double y1 = Double.parseDouble(txtY1.getText().trim());
            double x2 = Double.parseDouble(txtX2.getText().trim());
            double y2 = Double.parseDouble(txtY2.getText().trim());
            areaSalida.append("Punto medio = " + calcularPuntoMedio(x1, y1, x2, y2) + "\n\n");
        } catch (NumberFormatException ex) {
            areaSalida.append("Error: Coordenadas inválidas (deben ser numéricas).\n\n");
        }
    }

    private void ejecutarCuadratica() {
        try {
            double a = Double.parseDouble(txtA.getText().trim());
            double b = Double.parseDouble(txtB.getText().trim());
            double c = Double.parseDouble(txtC.getText().trim());
            areaSalida.append("Raíces cuadrática: " + calcularRaicesCuadratica(a, b, c) + "\n\n");
        } catch (NumberFormatException ex) {
            areaSalida.append("Error: Los coeficientes a, b y c deben ser numéricos.\n\n");
        } catch (IllegalArgumentException | ArithmeticException ex) {
            areaSalida.append("Excepción cuadrática: " + ex.getMessage() + "\n\n");
        }
    }

    private void ejecutarConversionBase() {
        try {
            int numero = Integer.parseInt(txtNumBase10.getText().trim());
            int base = Integer.parseInt(txtBaseDestino.getText().trim());
            areaSalida.append("Conversión (" + numero + ")10 a base " + base + " = " + convertirBase(numero, base) + "\n\n");
        } catch (NumberFormatException ex) {
            areaSalida.append("Error: Ingrese números enteros válidos para valor y base.\n\n");
        } catch (IllegalArgumentException | ArithmeticException ex) {
            areaSalida.append("Excepción de conversión de base: " + ex.getMessage() + "\n\n");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Excepciones3().setVisible(true));
    }
}