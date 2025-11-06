import javax.swing.*;
import java.awt.event.*;

public class CalculatorGUI extends JFrame implements ActionListener {
    private final JTextField text;
    private double num1 = 0, num2 = 0, result = 0;
    private char operator;

    public CalculatorGUI() {
        setTitle("Calculator");
        setSize(350, 450);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        text = new JTextField();
        text.setBounds(30, 40, 280, 30);
        add(text);

        String[] buttons = {
            "7","8","9","/","4","5","6","*",
            "1","2","3","-","0",".","=","+"
        };

        int x = 30, y = 100;
        for (int i = 0; i < buttons.length; i++) {
            JButton btn = new JButton(buttons[i]);
            btn.setBounds(x, y, 60, 40);
            add(btn);
            btn.addActionListener(this);
            x += 70;
            if ((i + 1) % 4 == 0) { x = 30; y += 50; }
        }
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String s = e.getActionCommand();
        if ((s.charAt(0) >= '0' && s.charAt(0) <= '9') || s.equals(".")) {
            text.setText(text.getText() + s);
        } else if ("+-*/%^".contains(s)) {
            if (!text.getText().isEmpty()) {
                num1 = Double.parseDouble(text.getText());
                operator = s.charAt(0);
                text.setText("");
            }
        } else if (s.equals("=")) {
            if (!text.getText().isEmpty()) {
                num2 = Double.parseDouble(text.getText());
                switch (operator) {
                    case '+': result = num1 + num2; break;
                    case '-': result = num1 - num2; break;
                    case '*': result = num1 * num2; break;
                    case '/': result = num1 / num2; break;
                    case '%': result = num1 % num2; break;
                    case '^': result = Math.pow (num1 , num2);

                        if (num2 == 0) { text.setText("Error"); return; }
                        result = num1 / num2; break;
                }
                text.setText(String.valueOf(result));
                num1 = result;
            }
        }
    }

    public static void main(String[] args) { new CalculatorGUI(); }
}
