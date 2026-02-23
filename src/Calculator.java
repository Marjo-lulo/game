import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class Calculator {
    int bw = 360;
    int bh = 540;

    Color cl = new Color(212, 212, 212);
    Color cd = new Color(80, 80, 80);
    Color cb = new Color(28, 28, 28);
    Color co = new Color(255, 149, 0);

    String[] buttonValues = {
            "AC", "+/-", "%", "÷",
            "7", "8", "9", "×",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "0", ".", "√", "="
    };
    String[] rightSymbols = {"÷", "×", "-", "+", "="};
    String[] topSymbols = {"AC", "+/-", "%"};

    JFrame fr = new JFrame("Calculator");
    JLabel le = new JLabel();
    JPanel pl = new JPanel();
    JPanel btn = new JPanel();

    String A = "0";
    String B = null;
    String op = null;

    Calculator() {
        fr.setSize(bw, bh);
        fr.setLocationRelativeTo(null);
        fr.setResizable(false);
        fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fr.setLayout(new BorderLayout());

        le.setBackground(cb);
        le.setForeground(Color.white);
        le.setFont(new Font("Arial", Font.PLAIN, 80));
        le.setHorizontalAlignment(JLabel.RIGHT);
        le.setText("0");
        le.setOpaque(true);

        pl.setLayout(new BorderLayout());
        pl.add(le);
        fr.add(pl, BorderLayout.NORTH);

        btn.setLayout(new GridLayout(5, 4));
        btn.setBackground(cb);
        fr.add(btn);

        for (int i = 0; i < buttonValues.length; i++) {
            JButton bu = new JButton();
            String buV = buttonValues[i];
            bu.setFont(new Font("Arial", Font.PLAIN, 30));
            bu.setText(buV);
            bu.setFocusable(false);
            bu.setBorder(new LineBorder(cb));

            if (Arrays.asList(topSymbols).contains(buV)) {
                bu.setBackground(cl);
                bu.setForeground(cb);
            } else if (Arrays.asList(rightSymbols).contains(buV)) {
                bu.setBackground(co);
                bu.setForeground(Color.white);
            } else {
                bu.setBackground(cd);
                bu.setForeground(Color.white);
            }

            btn.add(bu);

            bu.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    JButton b = (JButton) e.getSource();
                    String buV = b.getText();
                    
                    if (Arrays.asList(rightSymbols).contains(buV)) {
                        if (buV.equals("=")) {
                            if (A != null && op != null) {
                                B = le.getText();
                                double numA = Double.parseDouble(A);
                                double numB = Double.parseDouble(B);

                                switch (op) {
                                    case "+" -> le.setText(Re(numA + numB));
                                    case "-" -> le.setText(Re(numA - numB));
                                    case "*" -> le.setText(Re(numA * numB));
                                    case "/" -> le.setText(Re(numA / numB));
                                }
                                clearAll();
                            }
                        } else if ("+-×÷".contains(buV)) {
                            if (op == null) {
                                A = le.getText();
                                le.setText("0");
                                B = "0";
                            }
                            switch (buV) {
                                case "+" -> op = "+";
                                case "-" -> op = "-";
                                case "×" -> op = "*";
                                case "÷" -> op = "/";
                            }
                        }
                    }
                    else if (Arrays.asList(topSymbols).contains(buV)) {
                        if (buV.equals("AC")) {
                            clearAll();
                            le.setText("0");
                        } else if (buV.equals("+/-")) {
                            double num = Double.parseDouble(le.getText());
                            num *= -1;
                            le.setText(Re(num));
                        } else if (buV.equals("%")) {
                            double num = Double.parseDouble(le.getText());
                            num /= 100;
                            le.setText(Re(num));
                        }
                    }

                    else {
                        if (buV.equals(".")) {
                            if (!le.getText().contains(".")) {
                                le.setText(le.getText() + ".");
                            }
                        }
                        else if (buV.equals("√")) {
                            double num = Double.parseDouble(le.getText());
                            if (num < 0) {
                                le.setText("Error");
                            } else {
                                num = Math.sqrt(num);
                                le.setText(Re(num));
                            }
                        }
                        else if ("0123456789".contains(buV)) {
                            if (le.getText().equals("0") || le.getText().equals("Error")) {
                                le.setText(buV);
                            } else {
                                le.setText(le.getText() + buV);
                            }
                        }
                    }
                }
            });
        }

        fr.setVisible(true);
    }

    void clearAll() {
        A = "0";
        op = null;
        B = null;
    }

    String Re(double num) {
        if (num % 1 == 0) {
            return Integer.toString((int) num);
        } else {
            return Double.toString(num);
        }
    }

    public static void main(String[] args) {
        new Calculator();
    }
}
