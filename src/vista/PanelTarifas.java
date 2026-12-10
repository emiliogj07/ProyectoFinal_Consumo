/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package vista;
import com.formdev.flatlaf.FlatClientProperties;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;

/**
 *
 * @author Emilio
 */
public class PanelTarifas extends javax.swing.JPanel {

    /**
     * Creates new form PanelTarifas
     */
  private JButton btnTarifaAgregar;
    private JButton btnTarifaEliminar;
    private JTextField txtTarifaBuscar;
    private JButton btnTarifaBuscar;
    private JButton btnTarifaVerTodas;

    public PanelTarifas() {
        initComponents();
        reorganizarDiseno();
        aplicarEstilos();
    }

    // Reordena los botones existentes y agrega Agregar, Eliminar y busqueda
    private void reorganizarDiseno() {
        btnTarifaAgregar = new JButton("Agregar");
        btnTarifaEliminar = new JButton("Eliminar");
        txtTarifaBuscar = new JTextField(22);
        txtTarifaBuscar.setPreferredSize(new Dimension(250, 30));
        btnTarifaBuscar = new JButton("Buscar");
        btnTarifaVerTodas = new JButton("Ver Todas");

        removeAll();
        setBackground(new Color(241, 245, 249));
        setLayout(new BorderLayout(0, 14));
        setBorder(BorderFactory.createEmptyBorder(22, 26, 22, 26));

        JPanel header = new JPanel(new GridLayout(2, 1, 0, 4));
        header.setOpaque(false);
        header.add(jLabel1);
        header.add(jLabel2);

        jPanel1.removeAll();
        jPanel1.setBackground(Color.WHITE);
        jPanel1.setLayout(new BorderLayout(0, 12));
        jPanel1.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(226, 232, 240)),
                BorderFactory.createEmptyBorder(14, 16, 16, 16)));

        JPanel barraSuperior = new JPanel(new GridLayout(2, 1, 0, 8));
        barraSuperior.setOpaque(false);

        JPanel filaAcciones = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        filaAcciones.setOpaque(false);
        filaAcciones.add(btnTarifaAgregar);
        filaAcciones.add(btnTarifaEditar);
        filaAcciones.add(btnTarifaEliminar);
        filaAcciones.add(btnCalcularRapido);

        JPanel filaBusqueda = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        filaBusqueda.setOpaque(false);
        JLabel lblBuscar = new JLabel("Buscar:");
        lblBuscar.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblBuscar.setForeground(new Color(51, 65, 85));
        filaBusqueda.add(lblBuscar);
        filaBusqueda.add(txtTarifaBuscar);
        filaBusqueda.add(btnTarifaBuscar);
        filaBusqueda.add(btnTarifaVerTodas);

        barraSuperior.add(filaAcciones);
        barraSuperior.add(filaBusqueda);

        jPanel1.add(barraSuperior, BorderLayout.NORTH);
        jPanel1.add(jScrollPane1, BorderLayout.CENTER);

        add(header, BorderLayout.NORTH);
        add(jPanel1, BorderLayout.CENTER);
        revalidate();
        repaint();
    }

    // Aplica los estilos de FlatLaf a botones y campo de busqueda
    private void aplicarEstilos() {
        String primario = "arc: 8; background: #0A66FF; foreground: #FFFFFF; hoverBackground: #0052D9; borderWidth: 0; font: bold";
        String secundario = "arc: 8; background: #FFFFFF; foreground: #0F172A; hoverBackground: #E2E8F0; borderColor: #CBD5E1; borderWidth: 1";
        String peligro = "arc: 8; background: #DC2626; foreground: #FFFFFF; hoverBackground: #B91C1C; borderWidth: 0; font: bold";

        btnTarifaAgregar.putClientProperty(FlatClientProperties.STYLE, primario);
        btnTarifaEditar.putClientProperty(FlatClientProperties.STYLE, secundario);
        btnTarifaEliminar.putClientProperty(FlatClientProperties.STYLE, peligro);
        btnCalcularRapido.putClientProperty(FlatClientProperties.STYLE, secundario);
        btnTarifaBuscar.putClientProperty(FlatClientProperties.STYLE, primario);
        btnTarifaVerTodas.putClientProperty(FlatClientProperties.STYLE, secundario);

        txtTarifaBuscar.putClientProperty(FlatClientProperties.STYLE, "arc: 8; margin: 2,8,2,8");
        txtTarifaBuscar.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "ID o nombre del tramo...");

        JButton[] botones = {
            btnTarifaAgregar, btnTarifaEditar, btnTarifaEliminar,
            btnCalcularRapido, btnTarifaBuscar, btnTarifaVerTodas
        };
        for (JButton btn : botones) {
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        }
    }

    public JButton getBtnTarifaAgregar() { return btnTarifaAgregar; }
    public JButton getBtnTarifaEditar() { return btnTarifaEditar; }
    public JButton getBtnTarifaEliminar() { return btnTarifaEliminar; }
    public JButton getBtnCalcularRapido() { return btnCalcularRapido; }
    public JTextField getTxtTarifaBuscar() { return txtTarifaBuscar; }
    public JButton getBtnTarifaBuscar() { return btnTarifaBuscar; }
    public JButton getBtnTarifaVerTodas() { return btnTarifaVerTodas; }
    public JTable getTblTarifas() { return tblTarifas; }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        btnTarifaEditar = new javax.swing.JButton();
        btnCalcularRapido = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblTarifas = new javax.swing.JTable();

        setBackground(new java.awt.Color(241, 245, 249));
        setPreferredSize(new java.awt.Dimension(830, 650));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(15, 23, 42));
        jLabel1.setText("Tarifas");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(100, 116, 139));
        jLabel2.setText("Consulta los tramos y calcula consumos");

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(226, 232, 240)));

        btnTarifaEditar.setText("Editar Tarifa");

        btnCalcularRapido.setText("Calculadora Rápida");

        tblTarifas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tblTarifas);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(btnTarifaEditar)
                .addGap(29, 29, 29)
                .addComponent(btnCalcularRapido)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 850, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTarifaEditar)
                    .addComponent(btnCalcularRapido))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 471, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(29, 29, 29)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 299, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 299, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(17, 17, 17)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCalcularRapido;
    private javax.swing.JButton btnTarifaEditar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblTarifas;
    // End of variables declaration//GEN-END:variables
}
