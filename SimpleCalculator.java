
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SimpleCalculator extends JFrame implements ActionListener {

    JTextField num1, num2;
    JLabel result;
    JButton add, sub, mul, div, clear;

    SimpleCalculator() {

        setTitle("Simple Calculator");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 2, 10, 10));

        JLabel l1 = new JLabel("Enter First Number:");
        num1 = new JTextField();

        JLabel l2 = new JLabel("Enter Second Number:");
        num2 = new JTextField();

        add = new JButton("Addition (+)");
        sub = new JButton("Subtraction (-)");
        mul = new JButton("Multiplication (*)");
        div = new JButton("Division (/)");
        clear = new JButton("Clear");

        result = new JLabel("Result: ");

        add(l1);
        add(num1);

        add(l2);
        add(num2);

        add(add);
        add(sub);

        add(mul);
        add(div);

        add(clear);
        add(result);

        add.addActionListener(this);
        sub.addActionListener(this);
        mul.addActionListener(this);
        div.addActionListener(this);
        clear.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        try {

            double a = Double.parseDouble(num1.getText());
            double b = Double.parseDouble(num2.getText());
            double ans = 0;

            if (e.getSource() == add) {
                ans = a + b;
            }

            else if (e.getSource() == sub) {
                ans = a - b;
            }

            else if (e.getSource() == mul) {
                ans = a * b;
            }

            else if (e.getSource() == div) {

                if (b == 0) {
                    JOptionPane.showMessageDialog(this,
                            "Cannot divide by zero!");
                    return;
                }

                ans = a / b;
            }

            else if (e.getSource() == clear) {
                num1.setText("");
                num2.setText("");
                result.setText("Result: ");
                return;
            }

            result.setText("Result: " + ans);

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                    "Please enter valid numbers!");
        }
    }

    public static void main(String[] args) {

        new SimpleCalculator();
    }
}
