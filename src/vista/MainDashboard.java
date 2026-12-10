/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;
import com.formdev.flatlaf.FlatClientProperties;
import controlador.DashboardController;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import modelo.Usuario;

/**
 *
 * @author Emilio
 */
public class MainDashboard extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MainDashboard.class.getName());

    /**
     * Creates new form MainDashboard
     */
private CardLayout cardLayout;
    private PanelMonitor panelMonitor;
    private PanelElectrodomesticos panelElectrodomesticos;
    private PanelTarifas panelTarifas;
    private PanelHistorial panelHistorial;
    private PanelAcercaDe panelAcercaDe;
    private JButton btnNavAcercaDe;
    private JButton btnSalir;

    /**
     * Creates new form MainDashboard
     */
    public MainDashboard() {
        initComponents();
        reorganizarSidebar();
        configurarPaneles();
        actualizarBotonActivo("MONITOR");
        setLocationRelativeTo(null);
    }

    public MainDashboard(Usuario usuario) {
        this();
        setTitle("Contador Eléctrico - " + usuario.getNombre() + " (" + usuario.getRol() + ")");
        new DashboardController(this, usuario);
    }

    // Reordena el menu lateral e integra las opciones Acerca de y Salir
    private void reorganizarSidebar() {
        btnNavAcercaDe = new JButton("Acerca de");
        btnSalir = new JButton("Salir");

        panelSidebar.removeAll();
        panelSidebar.setLayout(new BorderLayout());
        panelSidebar.setMinimumSize(new Dimension(220, 650));
        panelSidebar.setPreferredSize(new Dimension(220, 650));
        panelSidebar.setMaximumSize(new Dimension(220, Integer.MAX_VALUE));

        JPanel panelTop = new JPanel();
        panelTop.setOpaque(false);
        panelTop.setLayout(new BoxLayout(panelTop, BoxLayout.Y_AXIS));
        panelTop.setBorder(BorderFactory.createEmptyBorder(30, 16, 16, 16));

        lblLogotitulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        lblLogoSub.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelTop.add(lblLogotitulo);
        panelTop.add(Box.createVerticalStrut(4));
        panelTop.add(lblLogoSub);
        panelTop.add(Box.createVerticalStrut(28));

        JButton[] navBotones = {btnNavMonitor, btnNavEquipos, btnNavTarifas, btnNavHistorial, btnNavAcercaDe};
        for (JButton btn : navBotones) {
            configurarBotonSidebar(btn);
            panelTop.add(btn);
            panelTop.add(Box.createVerticalStrut(8));
        }

        JPanel panelBottom = new JPanel();
        panelBottom.setOpaque(false);
        panelBottom.setLayout(new BoxLayout(panelBottom, BoxLayout.Y_AXIS));
        panelBottom.setBorder(BorderFactory.createEmptyBorder(8, 16, 22, 16));

        configurarBotonSidebar(btnCerrarSesion);
        configurarBotonSidebar(btnSalir);
        panelBottom.add(btnCerrarSesion);
        panelBottom.add(Box.createVerticalStrut(8));
        panelBottom.add(btnSalir);

        panelSidebar.add(panelTop, BorderLayout.NORTH);
        panelSidebar.add(panelBottom, BorderLayout.SOUTH);
        panelSidebar.revalidate();
        panelSidebar.repaint();
    }

    // Aplica tamano, fuente y cursor uniforme a los botones del menu lateral
    private void configurarBotonSidebar(JButton btn) {
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        btn.setPreferredSize(new Dimension(188, 38));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    }

    // Registra los paneles dentro de panelContenido usando CardLayout
    private void configurarPaneles() {
        cardLayout = new CardLayout();
        panelContenido.setLayout(cardLayout);

        panelMonitor = new PanelMonitor();
        panelElectrodomesticos = new PanelElectrodomesticos();
        panelTarifas = new PanelTarifas();
        panelHistorial = new PanelHistorial();
        panelAcercaDe = new PanelAcercaDe();

        panelContenido.add(panelMonitor, "MONITOR");
        panelContenido.add(panelElectrodomesticos, "EQUIPOS");
        panelContenido.add(panelTarifas, "TARIFAS");
        panelContenido.add(panelHistorial, "HISTORIAL");
        panelContenido.add(panelAcercaDe, "ACERCA_DE");
    }

    public void mostrarVista(String nombreVista) {
        cardLayout.show(panelContenido, nombreVista);
        actualizarBotonActivo(nombreVista);
    }

    // Resalta el boton activo segun el color de fondo del menu lateral
    // Aplica colores visibles a los botones del menu lateral segun el fondo
    private void actualizarBotonActivo(String nombreVista) {
        Color bg = panelSidebar.getBackground();
        boolean esOscuro = (bg.getRed() + bg.getGreen() + bg.getBlue()) / 3 < 128;

        String normal = esOscuro
                ? "arc: 8; background: #192F59; foreground: #E2E8F0; hoverBackground: #254175; pressedBackground: #1E3A6D; borderWidth: 0; focusWidth: 0; margin: 6,12,6,12"
                : "arc: 8; background: #FFFFFF; foreground: #334155; hoverBackground: #F1F5F9; borderWidth: 0; focusWidth: 0; margin: 6,12,6,12";
        String activo = esOscuro
                ? "arc: 8; background: #0A66FF; foreground: #FFFFFF; hoverBackground: #0052D9; borderWidth: 0; focusWidth: 0; font: bold; margin: 6,12,6,12"
                : "arc: 8; background: #EFF6FF; foreground: #0A66FF; hoverBackground: #DBEAFE; borderWidth: 0; focusWidth: 0; font: bold; margin: 6,12,6,12";
        String salir = esOscuro
                ? "arc: 8; background: #192F59; foreground: #FCA5A5; hoverBackground: #7F1D1D; pressedBackground: #991B1B; borderWidth: 0; focusWidth: 0; margin: 6,12,6,12"
                : "arc: 8; background: #FFFFFF; foreground: #DC2626; hoverBackground: #FEE2E2; borderWidth: 0; focusWidth: 0; margin: 6,12,6,12";

        btnNavMonitor.putClientProperty(FlatClientProperties.STYLE, "MONITOR".equals(nombreVista) ? activo : normal);
        btnNavEquipos.putClientProperty(FlatClientProperties.STYLE, "EQUIPOS".equals(nombreVista) ? activo : normal);
        btnNavTarifas.putClientProperty(FlatClientProperties.STYLE, "TARIFAS".equals(nombreVista) ? activo : normal);
        btnNavHistorial.putClientProperty(FlatClientProperties.STYLE, "HISTORIAL".equals(nombreVista) ? activo : normal);
        btnNavAcercaDe.putClientProperty(FlatClientProperties.STYLE, "ACERCA_DE".equals(nombreVista) ? activo : normal);
        btnCerrarSesion.putClientProperty(FlatClientProperties.STYLE, normal);
        btnSalir.putClientProperty(FlatClientProperties.STYLE, salir);
    }

    public PanelMonitor getPanelMonitor() { return panelMonitor; }
    public PanelElectrodomesticos getPanelElectrodomesticos() { return panelElectrodomesticos; }
    public PanelTarifas getPanelTarifas() { return panelTarifas; }
    public PanelHistorial getPanelHistorial() { return panelHistorial; }
    public JButton getBtnNavMonitor() { return btnNavMonitor; }
    public JButton getBtnNavEquipos() { return btnNavEquipos; }
    public JButton getBtnNavTarifas() { return btnNavTarifas; }
    public JButton getBtnNavHistorial() { return btnNavHistorial; }
    public JButton getBtnNavAcercaDe() { return btnNavAcercaDe; }
    public JButton getBtnCerrarSesion() { return btnCerrarSesion; }
    public JButton getBtnSalir() { return btnSalir; }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelSidebar = new javax.swing.JPanel();
        lblLogotitulo = new javax.swing.JLabel();
        lblLogoSub = new javax.swing.JLabel();
        btnNavMonitor = new javax.swing.JButton();
        btnNavEquipos = new javax.swing.JButton();
        btnNavTarifas = new javax.swing.JButton();
        btnNavHistorial = new javax.swing.JButton();
        btnCerrarSesion = new javax.swing.JButton();
        panelContenido = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Contador Eléctrico");
        setPreferredSize(new java.awt.Dimension(1050, 650));
        getContentPane().setLayout(new javax.swing.BoxLayout(getContentPane(), javax.swing.BoxLayout.LINE_AXIS));

        panelSidebar.setBackground(new java.awt.Color(16, 35, 71));
        panelSidebar.setPreferredSize(new java.awt.Dimension(220, 650));

        lblLogotitulo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblLogotitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblLogotitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblLogotitulo.setText("Contador Eléctrico");

        lblLogoSub.setForeground(new java.awt.Color(148, 163, 184));
        lblLogoSub.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblLogoSub.setText("Controla tu consumo");

        btnNavMonitor.setText("Monitor");
        btnNavMonitor.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnNavMonitor.setPreferredSize(new java.awt.Dimension(185, 38));

        btnNavEquipos.setText("Electrodomésticos");
        btnNavEquipos.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnNavEquipos.setPreferredSize(new java.awt.Dimension(185, 38));

        btnNavTarifas.setText("Tarifas");
        btnNavTarifas.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnNavTarifas.setPreferredSize(new java.awt.Dimension(185, 38));

        btnNavHistorial.setText("Historial");
        btnNavHistorial.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnNavHistorial.setPreferredSize(new java.awt.Dimension(185, 38));

        btnCerrarSesion.setText("Cerrar Sesión");
        btnCerrarSesion.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnCerrarSesion.setPreferredSize(new java.awt.Dimension(185, 38));

        javax.swing.GroupLayout panelSidebarLayout = new javax.swing.GroupLayout(panelSidebar);
        panelSidebar.setLayout(panelSidebarLayout);
        panelSidebarLayout.setHorizontalGroup(
            panelSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelSidebarLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblLogotitulo, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(panelSidebarLayout.createSequentialGroup()
                        .addGroup(panelSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelSidebarLayout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addComponent(lblLogoSub, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(panelSidebarLayout.createSequentialGroup()
                                .addGap(10, 10, 10)
                                .addGroup(panelSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(btnNavMonitor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnNavEquipos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnNavTarifas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnNavHistorial, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnCerrarSesion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(0, 13, Short.MAX_VALUE)))
                .addContainerGap())
        );
        panelSidebarLayout.setVerticalGroup(
            panelSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelSidebarLayout.createSequentialGroup()
                .addGap(118, 118, 118)
                .addComponent(lblLogotitulo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblLogoSub)
                .addGap(30, 30, 30)
                .addComponent(btnNavMonitor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(btnNavEquipos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(btnNavTarifas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(btnNavHistorial, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(btnCerrarSesion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(145, Short.MAX_VALUE))
        );

        getContentPane().add(panelSidebar);

        panelContenido.setBackground(new java.awt.Color(244, 246, 250));
        panelContenido.setLayout(new java.awt.BorderLayout());
        getContentPane().add(panelContenido);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new MainDashboard().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCerrarSesion;
    private javax.swing.JButton btnNavEquipos;
    private javax.swing.JButton btnNavHistorial;
    private javax.swing.JButton btnNavMonitor;
    private javax.swing.JButton btnNavTarifas;
    private javax.swing.JLabel lblLogoSub;
    private javax.swing.JLabel lblLogotitulo;
    private javax.swing.JPanel panelContenido;
    private javax.swing.JPanel panelSidebar;
    // End of variables declaration//GEN-END:variables
}
