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
public class PanelElectrodomesticos extends javax.swing.JPanel {

    /**
     * Creates new form PanelElectrodomesticos
     */
 private JTextField txtEqBuscar;
    private JButton btnEqBuscar;
    private JButton btnEqVerTodos;

    public PanelElectrodomesticos() {
        initComponents();
        reorganizarDiseno();
        aplicarEstilos();
    }

    // Reordena los botones existentes y agrega la barra de busqueda
    private void reorganizarDiseno() {
        txtEqBuscar = new JTextField(22);
        txtEqBuscar.setPreferredSize(new Dimension(250, 30));
        btnEqBuscar = new JButton("Buscar");
        btnEqVerTodos = new JButton("Ver Todos");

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
        filaAcciones.add(btnEqAgregar);
        filaAcciones.add(btnEqEditar);
        filaAcciones.add(btnEqEliminar);
        filaAcciones.add(btnEqToggle);
        filaAcciones.add(btnEqImportar);

        JPanel filaBusqueda = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        filaBusqueda.setOpaque(false);
        JLabel lblBuscar = new JLabel("Buscar:");
        lblBuscar.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblBuscar.setForeground(new Color(51, 65, 85));
        filaBusqueda.add(lblBuscar);
        filaBusqueda.add(txtEqBuscar);
        filaBusqueda.add(btnEqBuscar);
        filaBusqueda.add(btnEqVerTodos);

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

        btnEqAgregar.putClientProperty(FlatClientProperties.STYLE, primario);
        btnEqEditar.putClientProperty(FlatClientProperties.STYLE, secundario);
        btnEqEliminar.putClientProperty(FlatClientProperties.STYLE, peligro);
        btnEqToggle.putClientProperty(FlatClientProperties.STYLE, secundario);
        btnEqImportar.putClientProperty(FlatClientProperties.STYLE, secundario);
        btnEqBuscar.putClientProperty(FlatClientProperties.STYLE, primario);
        btnEqVerTodos.putClientProperty(FlatClientProperties.STYLE, secundario);

        txtEqBuscar.putClientProperty(FlatClientProperties.STYLE, "arc: 8; margin: 2,8,2,8");
        txtEqBuscar.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "ID, nombre o categoría...");

        JButton[] botones = {btnEqAgregar, btnEqEditar, btnEqEliminar, btnEqToggle, btnEqImportar, btnEqBuscar, btnEqVerTodos};
        for (JButton btn : botones) {
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        }
    }

    public JButton getBtnEqAgregar() { return btnEqAgregar; }
    public JButton getBtnEqEditar() { return btnEqEditar; }
    public JButton getBtnEqEliminar() { return btnEqEliminar; }
    public JButton getBtnEqToggle() { return btnEqToggle; }
    public JButton getBtnEqImportar() { return btnEqImportar; }
    public JTextField getTxtEqBuscar() { return txtEqBuscar; }
    public JButton getBtnEqBuscar() { return btnEqBuscar; }
    public JButton getBtnEqVerTodos() { return btnEqVerTodos; }
    public JTable getTblElectrodomesticos() { return tblElectrodomesticos; }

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
        btnEqAgregar = new javax.swing.JButton();
        btnEqEditar = new javax.swing.JButton();
        btnEqEliminar = new javax.swing.JButton();
        btnEqToggle = new javax.swing.JButton();
        btnEqImportar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblElectrodomesticos = new javax.swing.JTable();

        setBackground(new java.awt.Color(241, 245, 249));
        setPreferredSize(new java.awt.Dimension(830, 650));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(15, 23, 42));
        jLabel1.setText("Electrodomésticos");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(100, 116, 139));
        jLabel2.setText("Administra los equipos de tu hogar");

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(226, 232, 240)));

        btnEqAgregar.setText("Agregar");
        btnEqAgregar.addActionListener(this::btnEqAgregarActionPerformed);

        btnEqEditar.setText("Editar");

        btnEqEliminar.setText("Eliminar");

        btnEqToggle.setText("Encender / Apagar");

        btnEqImportar.setText("Importar CSV/TXT");

        tblElectrodomesticos.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tblElectrodomesticos);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(98, 98, 98)
                .addComponent(btnEqAgregar)
                .addGap(34, 34, 34)
                .addComponent(btnEqEditar)
                .addGap(34, 34, 34)
                .addComponent(btnEqEliminar)
                .addGap(32, 32, 32)
                .addComponent(btnEqToggle)
                .addGap(31, 31, 31)
                .addComponent(btnEqImportar)
                .addContainerGap(129, Short.MAX_VALUE))
            .addComponent(jScrollPane1)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnEqAgregar)
                    .addComponent(btnEqEditar)
                    .addComponent(btnEqEliminar)
                    .addComponent(btnEqToggle)
                    .addComponent(btnEqImportar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 479, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 299, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 299, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(38, 38, 38)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(12, 12, 12))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnEqAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEqAgregarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnEqAgregarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEqAgregar;
    private javax.swing.JButton btnEqEditar;
    private javax.swing.JButton btnEqEliminar;
    private javax.swing.JButton btnEqImportar;
    private javax.swing.JButton btnEqToggle;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblElectrodomesticos;
    // End of variables declaration//GEN-END:variables
}
