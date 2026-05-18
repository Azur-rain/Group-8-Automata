import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class DivisionAlgo extends JFrame implements ActionListener {

    JTextField inputField1;
    JTextField inputField2;
    JTextArea output;
    JButton computeBtn;

    public DivisionAlgo() {
        setTitle("Division Algorithm");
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
        output.setFont(new Font("SansSerif", Font.BOLD, 15));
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

            if (!isValidInput(int1)) {
                return;
            }

            try {
                int int2 = Integer.parseInt(inputField2.getText().trim());

                if (!isValidInput(int2)) {
                    return;
                }

                DivisionAlgoLogic division = new DivisionAlgoLogic(int1, int2);
                division.calculate();
                division.displayResult(output);

            } catch (NumberFormatException ex) {
                output.setText("Error: Invalid input (not an integer).\n");
            }

        } catch (NumberFormatException ex) {
            output.setText("Error: Invalid input (not an integer).\n");
        }
    }

    public boolean isValidInput(int input) {
        if (input <= 0) {
            output.setText("Error: Input must be a positive non-zero integer.\n");
            return false;
        }
        return true;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DivisionAlgo());
    }
}

class DivisionAlgoLogic {
    private int int1;
    private int int2;

    int dividend, divisor, quotient, remainder;

    public DivisionAlgoLogic(int int1, int int2) {
        this.int1 = int1;
        this.int2 = int2;
    }

    public void calculate() {

        dividend = Math.max(int1, int2);
        divisor = Math.min(int1, int2);

        quotient = 0;
        remainder = dividend;

        while (remainder >= divisor) {
            remainder = remainder - divisor;
            quotient++;
        }
    }

    public void displayResult(JTextArea output) {

        String formula = dividend + " = " + divisor + " (" + quotient + ") + " + remainder;
        String answer = "The quotient is " + quotient + " and the remainder is " + remainder;

        output.append("SOLUTION: \n");
        output.append(formula + "\n");

        output.append("\nThe dividend is " + this.dividend + "\n");
        output.append("The divisor is " + this.divisor + "\n");
        output.append(answer);

    }

}