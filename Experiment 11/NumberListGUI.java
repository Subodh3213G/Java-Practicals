import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class NumberListGUI extends JFrame {
    private JTextField inputField;
    private JTextArea textArea;
    private LinkedList<Integer> numberList;

    public NumberListGUI() {
        // Initialize the list
        numberList = new LinkedList<>();

        // Create UI components
        inputField = new JTextField(10);
        JButton addButton = new JButton("Add");
        textArea = new JTextArea(5, 20);
        textArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(textArea);
        JButton sortButton = new JButton("Sort");
        JButton shuffleButton = new JButton("Shuffle");
        JButton reverseButton = new JButton("Reverse");

        // Top panel for input
        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Enter a number:"));
        topPanel.add(inputField);
        topPanel.add(addButton);

        // Bottom panel for control buttons
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(sortButton);
        bottomPanel.add(shuffleButton);
        bottomPanel.add(reverseButton);

        // Add listeners
        addButton.addActionListener(e -> addNumber());

        sortButton.addActionListener(e -> {
            Collections.sort(numberList);
            updateTextArea();
        });

        shuffleButton.addActionListener(e -> {
            Collections.shuffle(numberList);
            updateTextArea();
        });

        reverseButton.addActionListener(e -> {
            Collections.reverse(numberList);
            updateTextArea();
        });

        // Frame layout
        setLayout(new BorderLayout());
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        // Frame settings
        setTitle("Exercise20_02");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null); // Center on screen
        setVisible(true);
    }

    private void addNumber() {
        try {
            int number = Integer.parseInt(inputField.getText().trim());
            if (!numberList.contains(number)) {
                numberList.add(number);
                updateTextArea();
            }
            inputField.setText("");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number.");
        }
    }

    private void updateTextArea() {
        textArea.setText("");
        for (int num : numberList) {
            textArea.append(num + " ");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new NumberListGUI());
    }
}
