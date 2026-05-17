import java.util.Scanner;

public class DivisionAlgo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int int1 = 0;
        int int2 = 0;
        boolean validInput = false;

        do {
            try {
                System.out.print("Enter the first integer: ");
                int1 = scanner.nextInt();

                validInput = isValidInput(int1);

            } catch (Exception e) {
                System.out.println("Error: Invalid input (not an integer).\n");
                scanner.next();
                validInput = false;
            }
        } while (!validInput);

        do {
            try {
                System.out.print("Enter the second integer: ");
                int2 = scanner.nextInt();
                validInput = isValidInput(int2);
            } catch (Exception e) {
                System.out.println("Error: Invalid input (not an integer).\n");
                scanner.next();
                validInput = false;
            }
        } while (!validInput);
        scanner.close();

        DivisionAlgoLogic division = new DivisionAlgoLogic(int1, int2);
        division.calculate();
    }

    public static boolean isValidInput(int input) {
        if (input <= 0) {
            System.out.println("Error: Input must be a positive non-zero integer.\n");
            return false;
        }
        return true;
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
        printResult();
    }

    public void printResult() {

        String formula = dividend + " = " + divisor + " (" + quotient + ") + " + remainder;
        String answer = "The quotient is " + quotient + " and the remainder is " + remainder;

        System.out.println("SOLUTION: ");
        System.out.println(formula);

        System.out.println("\nThe dividend is " + this.dividend);
        System.out.println("The divisor is " + this.divisor);
        System.out.println(answer);

    }

}