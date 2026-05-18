import java.util.Scanner;

public class TextApplication {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Enter text:");
            String inputString = scanner.nextLine();

            System.out.println("Enter start character:");
            char startChar = scanner.next().charAt(0);

            System.out.println("Enter end character:");
            char endChar = scanner.next().charAt(0);

            Text textDocument = new Text(inputString);

            System.out.println("\nOriginal text:");
            System.out.println(textDocument.toString());

            textDocument.processSubstrings(startChar, endChar);

            System.out.println("\nResult:");
            System.out.println(textDocument.toString());

        } catch (IllegalArgumentException e) {
            System.err.println("Validation error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Unexpected error: " + e.getMessage());
        }
    }
}