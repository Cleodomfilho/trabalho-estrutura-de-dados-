
import javax.swing.SwingUtilities;

public class TesteSistema {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SistemaAtendimento sistema = new SistemaAtendimento();
            new Login(sistema).setVisible(true);
        });
    }
}
