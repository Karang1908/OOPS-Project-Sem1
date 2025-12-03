package client;
import javax.swing.*;

public class ClientMain{
    private ServerConnection connection;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ClientMain().start());
    }

    public void start() {
        connection = new ServerConnection();

        // Simple dialog to get server info
        String server = JOptionPane.showInputDialog("Enter Server Address (e.g., localhost):", "localhost");
        if (server == null) System.exit(0);

        String portStr = JOptionPane.showInputDialog("Enter Port:", "12345");
        if (portStr == null) System.exit(0);

        int port = Integer.parseInt(portStr);

        if (connection.connect(server, port)) {
            new LoginFrame(this, connection);
        } else {
            JOptionPane.showMessageDialog(null, "Could not connect to server", "Error", JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }
    }

    public void showDashboard(String username) {
        new DashboardFrame(connection, username);

    }




}
