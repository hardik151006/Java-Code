import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener; // Interface from java.awt.event

// 1. Inherit from JFrame to make this a window
// 2. Implement ActionListener to handle button click events (Connecting to Unit 2)
public class LoginScreen extends JFrame implements ActionListener {

    // Declare UI components (Unit 6)
    private JLabel userLabel, passLabel;
    private JTextField userText;
    private JPasswordField passText;
    private JButton loginButton, resetButton;

    public LoginScreen() {
        // Window setup
        setTitle("Project Login System");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center on screen

        // Use a grid panel: 3 rows, 2 columns, 10px spacing
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        // Row 1: Username
        userLabel = new JLabel("Username:");
        userText = new JTextField();
        panel.add(userLabel);
        panel.add(userText);

        // Row 2: Password
        passLabel = new JLabel("Password:");
        passText = new JPasswordField();
        panel.add(passLabel);
        panel.add(passText);

        // Row 3: Action buttons
        loginButton = new JButton("Login");
        resetButton = new JButton("Reset");
        panel.add(loginButton);
        panel.add(resetButton);

        // Register the action listeners (passing 'this' because the class implements ActionListener)
        loginButton.addActionListener(this);
        resetButton.addActionListener(this);

        // Add panel to the main frame
        add(panel);
        setVisible(true);
    }

    // Implementing the mandatory abstract method from the ActionListener interface
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == loginButton) {
            String username = userText.getText();
            String password = new String(passText.getPassword());

            // Temporary mock authentication (replace with JDBC later in Unit 7)
            if (username.equals("admin") && password.equals("1234")) {
                JOptionPane.showMessageDialog(this, "Login Successful! Welcome " + username);
                // Next step: open your Dashboard window here
            } else {
                JOptionPane.showMessageDialog(this, "Invalid credentials. Try again.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else if (e.getSource() == resetButton) {
            userText.setText("");
            passText.setText("");
        }
    }

    public static void main(String[] args) {
        // Run the GUI inside the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> new LoginScreen());
    }
}