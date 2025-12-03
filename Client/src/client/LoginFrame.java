package client;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import common.Request;
import common.Response;

public class LoginFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private ServerConnection connection;
    private ClientMain main;

    //loginframe
    public LoginFrame(ClientMain main, ServerConnection connection){
        this.main = main;
        this.connection = connection;

        setTitle("Cloud File Manager - Login");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 2, 10, 10));

        add(new JLabel("Username:"));
        usernameField = new JTextField();
        add(usernameField);

        add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        add(passwordField);

        JButton loginButton = new JButton("Login");
        loginButton.addActionListener(e -> login());
        add(loginButton);

        JButton registerButton = new JButton("Register");
        registerButton.addActionListener(e -> register());
        add(registerButton);

        setVisible(true);
    }

    //login
    private void login() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        Request request = new Request();
        request.type = "LOGIN";
        request.username = username;
        request.password = password;

        Response response = connection.sendRequest(request);

        if ("SUCCESS".equals(response.status)) {
            JOptionPane.showMessageDialog(this, response.message);
            main.showDashboard(username);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, response.message, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    //register
    private void register() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        Request request = new Request();
        request.type = "REGISTER";
        request.username = username;
        request.password = password;

        Response response = connection.sendRequest(request);

        if ("SUCCESS".equals(response.status)) {
            JOptionPane.showMessageDialog(this, response.message);
        } else {
            JOptionPane.showMessageDialog(this, response.message, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

}
