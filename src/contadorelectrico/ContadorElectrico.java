package contadorelectrico;

import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.SwingUtilities;
import vista.LoginForm;

public class ContadorElectrico {

    public static void main(String[] args) {
        FlatLightLaf.setup();

        SwingUtilities.invokeLater(() -> {
            new LoginForm().setVisible(true);
        });
    }
}