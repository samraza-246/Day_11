import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator extends JFrame {
    private JTextField txtNum1, txtNum2, txtOperator, txtResult;
    private JButton btnEqual, btnClear;

    public Calculator() {
        setTitle("GUI Calculator");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // Labels
        JLabel lblNum1 = new JLabel("First Number:");
        lblNum1.setBounds(30, 30, 100, 30);
        add(lblNum1);

        JLabel lblNum2 = new JLabel("Second Number:");
        lblNum2.setBounds(30, 70, 100, 30);
        add(lblNum2);

        JLabel lblOperator = new JLabel("Operator (+,-,*,/):");
        lblOperator.setBounds(30, 110, 120, 30);
        add(lblOperator);

        JLabel lblResult = new JLabel("Result:");
        lblResult.setBounds(30, 150, 100, 30);
        add(lblResult);

        // Text Fields
        txtNum1 = new JTextField();
        txtNum1.setBounds(160, 30, 150, 30);
        add(txtNum1);

        txtNum2 = new JTextField();
        txtNum2.setBounds(160, 70, 150, 30);
        add(txtNum2);

        txtOperator = new JTextField();
        txtOperator.setBounds(160, 110, 150, 30);
        add(txtOperator);

        txtResult = new JTextField();
        txtResult.setBounds(160, 150, 150, 30);
        txtResult.setEditable(false);
        add(txtResult);

        // Buttons
        btnEqual = new JButton("=");
        btnEqual.setBounds(320, 110, 50, 30);
        add(btnEqual);

        btnClear = new JButton("Clear");
        btnClear.setBounds(320, 150, 70, 30);
        add(btnClear);

        // Action Listener for "="
        btnEqual.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double num1 = Double.parseDouble(txtNum1.getText());
                    double num2 = Double.parseDouble(txtNum2.getText());
                    String op = txtOperator.getText().trim();
                    double result = 0;

                    switch (op) {
                        case "+":
                            result = num1 + num2;
                            break;
                        case "-":
                            result = num1 - num2;
                            break;
                        case "*":
                            result = num1 * num2;
                            break;
                        case "/":
                            if (num2 != 0) {
                                result = num1 / num2;
                            } else {
                                JOptionPane.showMessageDialog(null, "Division by zero not allowed!");
                                return;
                            }
                            break;
                        default:
                            JOptionPane.showMessageDialog(null, "Invalid operator! Use +, -, *, /");
                            return;
                    }
                    txtResult.setText(String.valueOf(result));
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Please enter valid numbers!");
                }
            }
        });

        // Action Listener for "Clear"
        btnClear.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                txtNum1.setText("");
                txtNum2.setText("");
                txtOperator.setText("");
                txtResult.setText("");
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new Calculator();
    }
}
