package electroflow;
import electroflow.view.LoginDialog;
import javax.swing.*;
public class Main {
    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception ignored) {}
        SwingUtilities.invokeLater(() -> new LoginDialog().setVisible(true));
    }
}
