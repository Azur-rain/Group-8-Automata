import java.util.Scanner;

public class Collatz {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long input = 0;
        boolean isValid = false;

        System.out.println("This program will find all the terms of the Collatz sequence.");

        while (!isValid) {
            try {
                System.out.print("Input the initial value: ");
                input = sc.nextLong();
                isValid = isValidInt(input);
            } catch (Exception e) {
                System.out.println("INVALID OUTPUT\n");
                sc.next();
            }
        }
        if (isValidInt(input)) {
            collatzSequence(input);
        }
        sc.close();
    }

    public static boolean isValidInt(long number) {
        if (number <= 2) {
            System.out.println("INVALID OUTPUT\n");
            return false;
        }
        return true;
    }

    public static void collatzSequence(long number) {
        String numFormat = String.valueOf(number);
        //if (number > 999) numFormat = String.format("%,d", number);

        System.out.print("The Collatz Sequence are: " + numFormat);

        while (number != 1) {
            if ((number % 2) == 1) {
                number = (3 * number) + 1;
            } else number /= 2;

            numFormat = String.valueOf(number);
            //if (number > 999) numFormat = String.format("%,d", number);

            System.out.print(", " + numFormat);
        }
    }
}