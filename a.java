import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MultiplicationTableApp extends JFrame {
    private JTextField numberField;
    private JButton generateButton;
    private JList<String> tableList;
    private DefaultListModel<String> listModel;

    public MultiplicationTableApp() {
        // Configure Frame
        setTitle("Multiplication Table Generator");
        setSize(350, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Top Panel: Input and Button
        JPanel inputPanel = new JPanel(new FlowLayout());
        JLabel label = new JLabel("Enter Number:");
        numberField = new JTextField(8);
        generateButton = new JButton("Generate Table");

        inputPanel.add(label);
        inputPanel.add(numberField);
        inputPanel.add(generateButton);

        // Center: List Box with Scroll Pane
        listModel = new DefaultListModel<>();
        tableList = new JList<>(listModel);
        JScrollPane scrollPane = new JScrollPane(tableList);

        // Add components to the frame
        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Button Click Event Listener
        generateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                generateTable();
            }
        });
    }

    private void generateTable() {
        String inputText = numberField.getText().trim();

        if (inputText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number.", "Input Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int number = Integer.parseInt(inputText);

            // Clear previous items
            listModel.clear();

            // Populate multiplication table (1 to 10)
            for (int i = 1; i <= 10; i++) {
                listModel.addElement(number + " x " + i + " = " + (number * i));
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid input! Please enter an integer.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MultiplicationTableApp().setVisible(true);
        });
    }
}