/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class PanelAcercaDe extends JPanel {

    public PanelAcercaDe() {
        setBackground(new Color(241, 245, 249));
        setPreferredSize(new Dimension(830, 650));
        setLayout(new BorderLayout(0, 16));
        setBorder(BorderFactory.createEmptyBorder(22, 26, 22, 26));

        JPanel panelHeader = new JPanel(new GridLayout(2, 1, 0, 4));
        panelHeader.setOpaque(false);

        JLabel lblTitulo = new JLabel("Acerca de — Contador de Consumo Eléctrico v1.0");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitulo.setForeground(new Color(15, 23, 42));

        JLabel lblSub = new JLabel("Sistema de escritorio para gestionar electrodomésticos, proyectar costos en RD$ y controlar tu presupuesto.");
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblSub.setForeground(new Color(100, 116, 139));

        panelHeader.add(lblTitulo);
        panelHeader.add(lblSub);

        JPanel panelCentro = new JPanel(new GridLayout(2, 1, 0, 16));
        panelCentro.setOpaque(false);

        String manual =
            "1. Inicio de Sesión: Ingresa con tu correo y contraseña o crea una cuenta indicando tu presupuesto mensual.\n"
          + "2. Monitor en Vivo: Consulta tu consumo mensual (kWh), costo estimado (RD$), alertas al 85% y 100%, "
          + "ejecuta el simulador en vivo (1 segundo = 10 minutos) y registra el cierre de mes.\n"
          + "3. Electrodomésticos: Crea, edita, busca por ID/nombre/categoría, enciende o apaga, elimina e importa equipos CSV/TXT.\n"
          + "4. Tarifas: Consulta y busca tramos tarifarios, usa la calculadora rápida o administra bloques con rol ADMIN.\n"
          + "5. Historial: Filtra tus cierres por mes y año, y exporta facturas en .TXT o historial completo en .CSV.";

        String creadores =
            "Software: Contador de Consumo Eléctrico — Versión 1.0 (Java Swing + FlatLaf + MySQL)\n\n"
          + "• Emilio García — Líder del Equipo / Diseño UX-UI (Vista y Git Flow)\n"
          + "• Diego Suero — DBA (Administrador de BD) y Modelos POO\n"
          + "• Matthews Batista — Capa de Acceso a Datos JDBC / DAO (Soporte DBA)\n"
          + "• Miguel Ángel Merán — Lógica de Negocio, Tarifas y Gestión de Archivos\n"
          + "• Sebastián Estévez — SQA, Pruebas Funcionales, Controlador MVC y Simulador";

        panelCentro.add(crearTarjeta("Manual de Usuario Simplificado", manual));
        panelCentro.add(crearTarjeta("Sobre Nosotros — Equipo de Desarrollo", creadores));

        add(panelHeader, BorderLayout.NORTH);
        add(panelCentro, BorderLayout.CENTER);
    }

    private JPanel crearTarjeta(String titulo, String contenido) {
        JPanel card = new JPanel(new BorderLayout(0, 8));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(226, 232, 240)),
                BorderFactory.createEmptyBorder(14, 16, 14, 16)));

        JLabel lbl = new JLabel(titulo);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lbl.setForeground(new Color(15, 23, 42));

        JTextArea area = new JTextArea(contenido);
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        area.setForeground(new Color(51, 65, 85));
        area.setBackground(Color.WHITE);
        area.setBorder(null);

        JScrollPane scroll = new JScrollPane(area);
        scroll.setBorder(null);

        card.add(lbl, BorderLayout.NORTH);
        card.add(scroll, BorderLayout.CENTER);
        return card;
    }
}