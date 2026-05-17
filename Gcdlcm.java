import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Gcdlcm extends JFrame implements ActionListener {

    JTextField field1, field2;
    JTextArea output;
    JButton computeBtn;

    public Gcdlcm() {
        setTitle("GCD and LCM Calculator");
        setSize(600, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Input Panel
        JPanel panel = new JPanel(new GridLayout(3, 2, 8, 8));

        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(new JLabel("Enter the first integer:"));
        field1 = new JTextField();
        panel.add(field1);

        panel.add(new JLabel("Enter the second integer:"));
        field2 = new JTextField();
        panel.add(field2);

        computeBtn = new JButton("Compute");
        panel.add(new JLabel()); // spacer
        panel.add(computeBtn);

        add(panel, BorderLayout.NORTH);

        // Output Area
        output = new JTextArea();
        output.setEditable(false);
        output.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        output.setFont(new Font("SansSerif", Font.BOLD, 15));
        
        JScrollPane scrollPane = new JScrollPane(output);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(scrollPane, BorderLayout.CENTER);

        computeBtn.addActionListener(this);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        output.setText("");

        try {
            int a = Integer.parseInt(field1.getText().trim());
            int b = Integer.parseInt(field2.getText().trim());

            // Validation
            if (a <= 0 || b <= 0) {
                output.setText("Error: Please enter positive integers only.");
                return;
            }

            int m = Math.max(a, b);
            int n = Math.min(a, b);

            int origM = m, origN = n;

            output.append("SOLUTION:\n");

            // Euclidean Algorithm
            while (n != 0) {
                int q = m / n;
                int r = m % n;


                if (r != 0)
                    output.append(m + " = " + n + "(" + q + ") + " + r + "\n");
                else
                    output.append(m + " = " + n + "(" + q + ")\n");

                m = n;
                n = r;
            }

            int gcd = m;
            int lcm = (origM * origN) / gcd;

            String formattedGCD = String.format("%,d", gcd);
            String formattedLcm = String.format("%,d", lcm);
            String formattedM = String.format("%,d", origM);
            String formattedN = String.format("%,d", origN);

            output.append("\nThe integers are " + formattedM + " and " + formattedN + "\n");
            output.append("The greatest common divisor of " + formattedM + " and " + formattedN + " is " + formattedGCD + "\n");
            output.append("The least common multiple of " + formattedM + " and " + formattedN + " is " + formattedLcm);

        } catch (NumberFormatException ex) {
            output.setText("Error: Please enter numbers only.");
        }
    }

    public static void main(String[] args) {
        new Gcdlcm();
    }
}