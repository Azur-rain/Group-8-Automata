import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class EuclidianAlgoGUI extends JFrame implements ActionListener {

    JTextField inputField1;
    JTextField inputField2;
    JTextArea output;
    JButton computeBtn;

    public EuclidianAlgoGUI() {
        setTitle("Euclidean Algorithm");
        setSize(600, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));

       

        JPanel inputGrid = new JPanel(new GridLayout(3, 2, 8, 8));
        inputGrid.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        inputGrid.setAlignmentX(Component.LEFT_ALIGNMENT);

        inputGrid.add(new JLabel("Enter the first integer:"));
        inputField1 = new JTextField();
        inputGrid.add(inputField1);

        inputGrid.add(new JLabel("Enter the second integer:"));
        inputField2 = new JTextField();
        inputGrid.add(inputField2);

        computeBtn = new JButton("Compute");
        inputGrid.add(new JLabel());
        inputGrid.add(computeBtn);

        topPanel.add(inputGrid);
        add(topPanel, BorderLayout.NORTH);

        output = new JTextArea();
        output.setEditable(false);
        output.setFont(new Font("SansSerif", Font.BOLD, 13));
        output.setLineWrap(true);
        output.setWrapStyleWord(true);
        
        JScrollPane scrollPane = new JScrollPane(output);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        add(scrollPane, BorderLayout.CENTER);

        setLocationRelativeTo(null);
        setVisible(true);

        computeBtn.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        output.setText("");

        try {
            int int1 = Integer.parseInt(inputField1.getText().trim());
            int int2 = Integer.parseInt(inputField2.getText().trim());

            EuclidianAlgoLogic euclidian = new EuclidianAlgoLogic(int1, int2);
            euclidian.displayResult(output);

        } catch (NumberFormatException ex) {
            output.setText("Error: Invalid input (not an integer).\n");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EuclidianAlgoGUI());
    }
}

class EuclidianAlgoLogic {
    private int int1;
    private int int2;

    int originalDividend, originalDivisor, gcf, lcm;
    StringBuilder steps;

    public EuclidianAlgoLogic(int int1, int int2) {
        this.int1 = int1;
        this.int2 = int2;
        this.steps = new StringBuilder();
    }

    public void calculate() {
        int dividend = Math.max(int1, int2);
        int divisor = Math.min(int1, int2);

        originalDividend = dividend;
        originalDivisor = divisor;

        while (divisor != 0) {
            int temp = dividend;
            int quotient = 0;

            while (temp >= divisor) {
                temp -= divisor;
                quotient++;
            }

            int remainder = temp;

            if (remainder != 0)
                steps.append(dividend + " = " + divisor + " (" + quotient + ") + " + remainder + "\n");
            else
                steps.append(dividend + " = " + divisor + " (" + quotient + ")\n");

            dividend = divisor;
            divisor = remainder;

        }
        
        gcf = dividend;
        lcm = (int1 * int2) / gcf;

    }

    public void displayResult(JTextArea output) {
        output.append("SOLUTION:\n");
        calculate();
        output.append(steps.toString());
        output.append("\nThe integers are " + originalDividend + " and " + originalDivisor + "\n");
        output.append("The greatest common divisor of " + originalDividend + " and " + originalDivisor + " is " + gcf + "\n");
        output.append("The least common multiple of " + originalDividend + " and " + originalDivisor + " is " + lcm);
    }

}