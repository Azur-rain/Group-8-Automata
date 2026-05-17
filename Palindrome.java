import java.io.IOException;

class StringAnalyzer {
    private char[] characters;
    private int length;

    public StringAnalyzer(byte[] rawData, int totalBytes) {
        this.characters = new char[totalBytes];
        this.length = totalBytes;

        for (int i = 0; i < this.length; i++) {
            this.characters[i] = (char) rawData[i];
        }
    }

    public int getLength() {
        return length;
    }

    public boolean isPalindrome() {
        if (this.length == 0)
            return false;

        int leftIndex = 0;
        int rightIndex = this.length - 1;

        while (leftIndex < rightIndex) {
            char left = this.characters[leftIndex];
            char right = this.characters[rightIndex];

            if (left == ' ') {
                leftIndex++;
                continue;
            }
            if (right == ' ') {
                rightIndex--;
                continue;
            }

            if (left >= 'A' && left <= 'Z')
                left += 32;
            if (right >= 'A' && right <= 'Z')
                right += 32;

            if (left != right)
                return false;

            leftIndex++;
            rightIndex--;
        }

        return true;
    }

    public void printString() {
        System.out.print("You entered: ");
        for (int i = 0; i < this.length; i++) {
            System.out.print(this.characters[i]);
        }
        System.out.println();
        System.out.println("Length: " + this.getLength());

        if (this.isPalindrome()) {
            System.out.println("The word is a palindrome.");
        } else {
            System.out.println("The word is not a palindrome.");


        }

        // printAscii();
    }

    public void printAscii() {
        System.out.println("\nASCII values:");
        for (int i = 0; i < this.length; i++) {
            System.out.println("\"" + this.characters[i] + "\" = " + (int) this.characters[i]);
        }
    }
}

public class Palindrome {

    public static void main(String[] args) throws IOException {
        final byte[] buffer = new byte[128];
        int count = 0;

        System.out.print("Enter a word: ");

        int readByte;
        while ((readByte = System.in.read()) != '\n' && readByte != '\r' && readByte != -1) {
            if (count < buffer.length) {
                buffer[count++] = (byte) readByte;
            }

        }

        StringAnalyzer analyzer = new StringAnalyzer(buffer, count);

        analyzer.printString();

    }
}
