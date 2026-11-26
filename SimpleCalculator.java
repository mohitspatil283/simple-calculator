import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SimpleCalculator extends JFrame implements ActionListener {
    private final JTextField display;
    private double firstNumber = 0;
    private String operator = "";
    private boolean startNewNumber = true;

    public SimpleCalculator() {
        setTitle("Simple Calculator");
        setSize(360, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
        main.setBackground(new Color(245, 247, 250));

        display = new JTextField("0");
        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setFont(new Font("Arial", Font.BOLD, 30));
        display.setBackground(Color.WHITE);
        display.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(210, 216, 225)),
            BorderFactory.createEmptyBorder(12, 10, 12, 10)));
        main.add(display, BorderLayout.NORTH);

        JPanel buttons = new JPanel(new GridLayout(5, 4, 8, 8));
        buttons.setBackground(new Color(245, 247, 250));
        String[] keys = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", ".", "=", "+",
            "C", "←", "%", "Exit"
        };

        for (String key : keys) {
            JButton button = new JButton(key);
            button.setFont(new Font("Arial", Font.BOLD, 18));
            button.setFocusPainted(false);
            button.setForeground(new Color(35, 43, 55));
            button.setBackground(((key.equals("+") || key.equals("-") || key.equals("*") || key.equals("/") || key.equals("=") || key.equals("%")))
                ? new Color(220, 232, 250) : Color.WHITE);
            if (key.equals("C") || key.equals("Exit")) {
                button.setBackground(new Color(255, 226, 226));
            }
            button.addActionListener(this);
            buttons.add(button);
        }
        main.add(buttons, BorderLayout.CENTER);

        JLabel footer = new JLabel("Java Swing Calculator", SwingConstants.CENTER);
        footer.setFont(new Font("Arial", Font.PLAIN, 12));
        footer.setForeground(new Color(100, 110, 125));
        main.add(footer, BorderLayout.SOUTH);

        add(main);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String key = e.getActionCommand();
        String current = display.getText();

        if (key.equals("Exit")) {
            dispose();
        } else if (key.equals("C")) {
            display.setText("0");
            firstNumber = 0;
            operator = "";
            startNewNumber = true;
        } else if (key.equals("←")) {
            if (!startNewNumber && current.length() > 1) {
                display.setText(current.substring(0, current.length() - 1));
            } else {
                display.setText("0");
                startNewNumber = true;
            }
        } else if (key.matches("[0-9]")) {
            if (startNewNumber || current.equals("0")) {
                display.setText(key);
                startNewNumber = false;
            } else {
                display.setText(current + key);
            }
        } else if (key.equals(".")) {
            if (startNewNumber) {
                display.setText("0.");
                startNewNumber = false;
            } else if (!current.contains(".")) {
                display.setText(current + ".");
            }
        } else if (key.equals("%")) {
            try {
                display.setText(format(Double.parseDouble(current) / 100));
                startNewNumber = true;
            } catch (NumberFormatException ex) {
                showError();
            }
        } else if (key.equals("=")) {
            calculate();
        } else if ((key.equals("+") || key.equals("-") || key.equals("*") || key.equals("/"))) {
            try {
                firstNumber = Double.parseDouble(current);
                operator = key;
                startNewNumber = true;
            } catch (NumberFormatException ex) {
                showError();
            }
        }
    }

    private void calculate() {
        if (operator.isEmpty()) return;
        try {
            double secondNumber = Double.parseDouble(display.getText());
            double result;
            switch (operator) {
                case "+": result = firstNumber + secondNumber; break;
                case "-": result = firstNumber - secondNumber; break;
                case "*": result = firstNumber * secondNumber; break;
                case "/":
                    if (secondNumber == 0) {
                        display.setText("Cannot divide by zero");
                        operator = "";
                        startNewNumber = true;
                        return;
                    }
                    result = firstNumber / secondNumber;
                    break;
                default: return;
            }
            display.setText(format(result));
            operator = "";
            startNewNumber = true;
        } catch (NumberFormatException ex) {
            showError();
        }
    }

    private String format(double value) {
        if (value == (long) value) return String.valueOf((long) value);
        return String.valueOf(value);
    }

    private void showError() {
        display.setText("Error");
        operator = "";
        startNewNumber = true;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SimpleCalculator::new);
    }
}
