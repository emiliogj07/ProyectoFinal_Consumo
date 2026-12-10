/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;
import com.formdev.flatlaf.FlatClientProperties;
import dao.UsuarioDAO;
import java.awt.Cursor;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.prefs.Preferences;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import modelo.Usuario;
import util.ConexionDB;

/**
 *
 * @author Emilio
 */
public class LoginForm extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(LoginForm.class.getName());

    /**
     * Creates new form LoginForm
     */
private final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private final Preferences prefs = Preferences.userNodeForPackage(LoginForm.class);

    public LoginForm() {
        initComponents();
        aplicarEstilosFlatLaf();
        configurarEventosExtra();
        cargarCorreoRecordado();
        setLocationRelativeTo(null);
    }

    // Aplica estilos FlatLaf a los campos y botones del login
    private void aplicarEstilosFlatLaf() {
        txtCorreoLogin.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Correo electrónico");
        txtCorreoLogin.putClientProperty(FlatClientProperties.STYLE,
                "arc: 12; margin: 4,12,4,12; background: #F8FAFC; foreground: #0F172A; "
              + "borderColor: #CBD5E1; focusedBorderColor: #0A66FF");

        txtPassLogin.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Contraseña");
        txtPassLogin.putClientProperty(FlatClientProperties.STYLE,
                "arc: 12; margin: 4,12,4,12; background: #F8FAFC; foreground: #0F172A; "
              + "borderColor: #CBD5E1; focusedBorderColor: #0A66FF; showRevealButton: true");

        btnIngresar.putClientProperty(FlatClientProperties.STYLE,
                "arc: 12; background: #0A66FF; foreground: #FFFFFF; "
              + "hoverBackground: #0052D9; borderWidth: 0; font: bold +1");
        btnIngresar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        chkRecordar.setOpaque(false);

        getRootPane().setDefaultButton(btnIngresar);
    }

    // Precarga el correo si el usuario marco recordar sesion
    private void cargarCorreoRecordado() {
        String correoGuardado = prefs.get("correo_recordado", "");
        if (!correoGuardado.isEmpty()) {
            txtCorreoLogin.setText(correoGuardado);
            chkRecordar.setSelected(true);
        }
    }

    // Conecta el clic de la etiqueta de registro
    private void configurarEventosExtra() {
        lblRegistro.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                abrirDialogoRegistro();
            }
        });
    }

    // Muestra el formulario modal para registrar una nueva cuenta
    private void abrirDialogoRegistro() {
        JTextField txtNombre = new JTextField();
        JTextField txtCorreo = new JTextField();
        JPasswordField txtPass = new JPasswordField();
        JTextField txtPresupuesto = new JTextField("3000");

        JPanel panel = new JPanel(new GridLayout(0, 1, 5, 5));
        panel.add(new JLabel("Nombre completo:"));
        panel.add(txtNombre);
        panel.add(new JLabel("Correo electrónico:"));
        panel.add(txtCorreo);
        panel.add(new JLabel("Contraseña:"));
        panel.add(txtPass);
        panel.add(new JLabel("Presupuesto mensual (RD$):"));
        panel.add(txtPresupuesto);

        int opcion = JOptionPane.showConfirmDialog(this, panel, "Crear nueva cuenta",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (opcion == JOptionPane.OK_OPTION) {
            if (ConexionDB.getInstancia().getConexion() == null) {
                JOptionPane.showMessageDialog(this, "No se pudo conectar con MySQL. Verifica que el servicio esté activo.",
                        "Error de conexión", JOptionPane.ERROR_MESSAGE);
                return;
            }
            try {
                String nombre = txtNombre.getText().trim();
                String correo = txtCorreo.getText().trim();
                String pass = new String(txtPass.getPassword());
                double presupuesto = Double.parseDouble(txtPresupuesto.getText().trim());

                if (nombre.isEmpty() || correo.isEmpty() || pass.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Completa todos los campos.", "Campos vacíos", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                Usuario nuevo = new Usuario(nombre, correo, pass, "USUARIO", presupuesto);
                if (usuarioDAO.registrar(nuevo)) {
                    JOptionPane.showMessageDialog(this, "Cuenta creada. Ya puedes iniciar sesión.", "Registro exitoso", JOptionPane.INFORMATION_MESSAGE);
                    txtCorreoLogin.setText(correo);
                    txtPassLogin.setText("");
                    txtPassLogin.requestFocus();
                } else {
                    JOptionPane.showMessageDialog(this, "Ese correo ya está registrado.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "El presupuesto debe ser un número válido.", "Dato inválido", JOptionPane.WARNING_MESSAGE);
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Dato inválido", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelIzquierdo = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        panelDerecho = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtCorreoLogin = new javax.swing.JTextField();
        txtPassLogin = new javax.swing.JPasswordField();
        chkRecordar = new javax.swing.JCheckBox();
        lblRegistro = new javax.swing.JLabel();
        btnIngresar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Contador Eléctrico");
        setPreferredSize(new java.awt.Dimension(820, 500));
        setResizable(false);

        panelIzquierdo.setBackground(new java.awt.Color(16, 35, 71));
        panelIzquierdo.setPreferredSize(new java.awt.Dimension(320, 500));
        panelIzquierdo.setLayout(new java.awt.BorderLayout());

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/recursos/banner__login.png"))); // NOI18N
        panelIzquierdo.add(jLabel1, java.awt.BorderLayout.CENTER);

        panelDerecho.setBackground(new java.awt.Color(255, 255, 255));

        jLabel5.setBackground(new java.awt.Color(15, 23, 42));
        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(15, 23, 42));
        jLabel5.setText("Iniciar Sesión");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(100, 116, 139));
        jLabel6.setText("Accede a tu cuenta para continuar");

        txtCorreoLogin.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtCorreoLogin.addActionListener(this::txtCorreoLoginActionPerformed);

        txtPassLogin.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        chkRecordar.setForeground(new java.awt.Color(51, 65, 85));
        chkRecordar.setText("Recordar sesión");

        lblRegistro.setForeground(new java.awt.Color(10, 102, 255));
        lblRegistro.setText("¿No tienes cuenta? Regístrate");
        lblRegistro.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        btnIngresar.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnIngresar.setText("Iniciar Sesión");
        btnIngresar.addActionListener(this::btnIngresarActionPerformed);

        javax.swing.GroupLayout panelDerechoLayout = new javax.swing.GroupLayout(panelDerecho);
        panelDerecho.setLayout(panelDerechoLayout);
        panelDerechoLayout.setHorizontalGroup(
            panelDerechoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelDerechoLayout.createSequentialGroup()
                .addContainerGap(44, Short.MAX_VALUE)
                .addGroup(panelDerechoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelDerechoLayout.createSequentialGroup()
                        .addGroup(panelDerechoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnIngresar, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(panelDerechoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(txtCorreoLogin)
                                .addComponent(txtPassLogin, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(38, 38, 38))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelDerechoLayout.createSequentialGroup()
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 219, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(99, 99, 99))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelDerechoLayout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addGap(127, 127, 127))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelDerechoLayout.createSequentialGroup()
                .addGap(58, 58, 58)
                .addComponent(chkRecordar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblRegistro, javax.swing.GroupLayout.PREFERRED_SIZE, 194, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        panelDerechoLayout.setVerticalGroup(
            panelDerechoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelDerechoLayout.createSequentialGroup()
                .addGap(58, 58, 58)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel6)
                .addGap(18, 18, 18)
                .addComponent(txtCorreoLogin, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(37, 37, 37)
                .addComponent(txtPassLogin, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(panelDerechoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblRegistro)
                    .addComponent(chkRecordar))
                .addGap(29, 29, 29)
                .addComponent(btnIngresar, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(panelIzquierdo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(panelDerecho, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelIzquierdo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(panelDerecho, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtCorreoLoginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCorreoLoginActionPerformed
        // TODO add your handling code here:
        txtPassLogin.requestFocus();
    }//GEN-LAST:event_txtCorreoLoginActionPerformed

    private void btnIngresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIngresarActionPerformed
        // TODO add your handling code here:
        String correo = txtCorreoLogin.getText().trim();
        String pass = new String(txtPassLogin.getPassword());

        if (correo.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingresa tu correo y contraseña.", "Campos vacíos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (ConexionDB.getInstancia().getConexion() == null) {
            JOptionPane.showMessageDialog(this, "No se pudo conectar con MySQL. Verifica que el servicio esté activo.",
                    "Error de conexión", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Usuario usuario = usuarioDAO.autenticar(correo, pass);
        if (usuario == null) {
            JOptionPane.showMessageDialog(this, "Correo o contraseña incorrectos.", "Acceso denegado", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (chkRecordar.isSelected()) {
            prefs.put("correo_recordado", correo);
        } else {
            prefs.remove("correo_recordado");
        }

        new MainDashboard(usuario).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnIngresarActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new LoginForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnIngresar;
    private javax.swing.JCheckBox chkRecordar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel lblRegistro;
    private javax.swing.JPanel panelDerecho;
    private javax.swing.JPanel panelIzquierdo;
    private javax.swing.JTextField txtCorreoLogin;
    private javax.swing.JPasswordField txtPassLogin;
    // End of variables declaration//GEN-END:variables
}
