import java.util.Scanner;

public class EuclidianAlgo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the first integer: ");
        int int1 = scanner.nextInt();

        System.out.print("Enter the second integer: ");
        int int2 = scanner.nextInt();
        scanner.close();

        EuclidianAlgoLogic euclidian = new EuclidianAlgoLogic(int1, int2);
        euclidian.printResult();
    }
}

class EuclidianAlgoLogic {
    private int int1;
    private int int2;

    int originalDividend, originalDivisor, gcf, lcm;

    public EuclidianAlgoLogic(int int1, int int2) {
        this.int1 = int1;
        this.int2 = int2;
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
                System.out.println(dividend + " = " + divisor + " (" + quotient + ") + " + remainder);
            else
                System.out.println(dividend + " = " + divisor + " (" + quotient + ")");

            dividend = divisor;
            divisor = remainder;

        }
        
        gcf = dividend;
        lcm = (int1 * int2) / gcf;

    }

    public void printResult() {
        System.out.println("SOLUTION:");
        calculate();
        System.out.println("\nThe integers are " + originalDividend + " and " + originalDivisor);
        System.out.println("The greatest common divisor of " + originalDividend + " and " + originalDivisor + " is " + gcf);
        System.out.println("The least common multiple of " + originalDividend + " and " + originalDivisor + " is " + lcm);
    }

}