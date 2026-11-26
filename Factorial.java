
/**
 * Reads numbers from input.txt and writes their factorials to output.txt.
 *
 * @author MFROB
 * @version 1.0
 * @since 2026-11-26
 */

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public final class Factorial {

    /** The largest number whose factorial fits in a long. */
    private static final int MAX_NUMBER = 20;

    /** Private constructor to prevent instantiation. */
    private Factorial() {
        throw new IllegalStateException("Utility class");
    }

    /**
     * Calculates a factorial recursively.
     *
     * @param number the number to calculate the factorial of
     * @return the factorial of the number
     */
    public static long recFactorial(final int number) {
        if (number <= 1) {
            return 1;
        }
        return number * recFactorial(number - 1);
    }

    /**
     * Reads input.txt line by line and writes results to output.txt.
     *
     * @param args unused
     */
    public static void main(final String[] args) {
        try (Scanner reader = new Scanner(new File("input.txt"));
            FileWriter writer = new FileWriter("output.txt")) {

            while (reader.hasNextLine()) {
                final String line = reader.nextLine().trim();
                try {
                    final int number = Integer.parseInt(line);
                    if (number < 0 || number > MAX_NUMBER) {
                        writer.write("Invalid input\n");
                    } else {
                        writer.write(number + "! = "
                            + recFactorial(number) + "\n");
                    }
                } catch (NumberFormatException error) {
                    writer.write("Invalid input\n");
                }
            }
        } catch (IOException error) {
            System.out.println("Could not read or write the files.");
        }
    }
}