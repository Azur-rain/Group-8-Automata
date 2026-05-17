import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CollatzGUI extends JFrame implements ActionListener {

    JTextField inputField;
    JTextArea output;
    JButton computeBtn;

    public CollatzGUI() {
        setTitle("Collatz Sequence Calculator");
        setSize(600, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));

        JLabel titleLabel = new JLabel("This program will find all the terms of the Collatz sequence.");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        topPanel.add(titleLabel);

        JPanel inputGrid = new JPanel(new GridLayout(2, 2, 8, 8));
        inputGrid.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        inputGrid.setAlignmentX(Component.LEFT_ALIGNMENT);

        inputGrid.add(new JLabel("Input the initial value:"));
        inputField = new JTextField();
        inputGrid.add(inputField);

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

        computeBtn.addActionListener(this);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        output.setText("");

        try {
            long input = Long.parseLong(inputField.getText().trim());

            if (!isValidInt(input)) {
                return;
            }

            collatzSequence(input);

        } catch (NumberFormatException ex) {
            output.setText("INVALID OUTPUT");
        }
    }

    public boolean isValidInt(long number) {
        if (number <= 2) {
            output.setText("INVALID OUTPUT");
            return false;
        }
        return true;
    }

    public void collatzSequence(long number) {
        String numFormat = String.valueOf(number);
        //if (number > 999) numFormat = String.format("%,d", number);

        output.append("The Collatz Sequence are: " + numFormat);

        while (number != 1) {
            if ((number % 2) == 1) {
                number = (3 * number) + 1;
            } else {
                number /= 2;
            }

            numFormat = String.valueOf(number);
            //if (number > 999) numFormat = String.format("%,d", number);

            output.append(", " + numFormat);
        }
    }

    public static void main(String[] args) {
        new CollatzGUI();
    }
}