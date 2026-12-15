
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        WordAnalyzer analyzer = new WordAnalyzer();

        boolean running = true;

        System.out.println("======================================");
        System.out.println("        TEXT ANALYZER PROGRAM");
        System.out.println("======================================");

        while (running) {

            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Analyze Wikipedia Page (URL)");
            System.out.println("2. Analyze PDF Document");
            System.out.println("3. Exit");
            System.out.println("===============================");

            System.out.print("Enter your choice: ");

            int choice;

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter a number.");
                continue;
            }

            switch (choice) {

                case 1:
                    System.out.print("Enter Wikipedia URL: ");
                    String url = scanner.nextLine();

                    try {
                        analyzer.analyzeWikipediaUrl(url);
                        analyzer.displayResults();
                    } catch (Exception e) {
                        System.out.println(
                                "Unable to analyze webpage: " + e.getMessage()
                        );
                    }
                    break;

                case 2:
                    System.out.print("Enter PDF file path: ");
                    String pdfPath = scanner.nextLine();

                    try {
                        analyzer.analyzePdf(pdfPath);
                        analyzer.displayResults();
                    } catch (Exception e) {
                        System.out.println(
                                "Unable to analyze PDF: " + e.getMessage()
                        );
                    }
                    break;

                case 3:
                    System.out.println("Thank you for using Text Analyzer!");
                    running = false;
                    break;

                default:
                    System.out.println(
                            "Invalid choice. Please select 1, 2, or 3."
                    );
            }
        }

        scanner.close();
    }
}
