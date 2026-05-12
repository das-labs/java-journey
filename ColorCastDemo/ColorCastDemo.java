/**
 * ColorCastDemo.java
 *
 * This tool demonstrates Java type casting, 8-bit signed overflows,
 * and data recovery using unsigned conversion.
 * Includes input validation for RGB ranges and character handling.
 *
 * Created as part of my Java learning journey.
 */


import java.util.InputMismatchException;
import java.util.Scanner;

public class ColorCastDemo {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int r = 0, g = 0, b = 0;

        while (true) {

            while (true) {
                System.out.println("Please enter R, G, B values (0–255):");
                System.out.println("R-value:");

                try {
                    r = scan.nextInt();
                    System.out.println("G-value:");
                    g = scan.nextInt();
                    System.out.println("B-value:");
                    b = scan.nextInt();

                    if (r >= 0 && r <= 255 && g >= 0 && g <= 255 && b >= 0 && b <= 255) {
                        break;
                    } else {
                        System.out.println("Values must be between 0 and 255!");
                        scan.nextLine();
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Error: Numbers only!");
                    scan.nextLine();
                }
            }

            byte rByte = (byte) r;
            byte gByte = (byte) g;
            byte bByte = (byte) b;

            int rPos = Byte.toUnsignedInt(rByte);
            int gPos = Byte.toUnsignedInt(gByte);
            int bPos = Byte.toUnsignedInt(bByte);

            System.out.printf("%nPreview: \u001B[48;2;%d;%d;%dm  \u001B[0m%n", rPos, gPos, bPos);
            System.out.printf("In memory (bytes): [%3d, %3d, %3d]%n", rByte, gByte, bByte);
            System.out.printf("Cast back (clean): [%3d, %3d, %3d]%n", rPos, gPos, bPos);

            System.out.print("\nRun again? (y/n): ");
            String choice = scan.next();
            if (!choice.equalsIgnoreCase("y")) {
                System.out.println("Goodbye!");
                break;
            }
        }
    }
}