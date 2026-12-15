/* 
* I certify that the Java code I am submitting is all my own work. 
* None of the code is copied from any source or any person.  
* I did not use AI to generate the code for my program. 
* Signed: Ebyan Hussein
* Date: 12/15/2026 
*/ 
/** 
* author Ebyan Hussein
* Date: 12/15/2026 
* Class: CSS405 
* Assignment: Group Project  
* File Name: Main.java 
* Description: This will run the code, also runs the display menu
* 
* References: GeeksforGeeks, W3 Schools, Old Java Assignments
* Links: https://www.w3schools.com/java/java_switch.asp, https://www.geeksforgeeks.org/java/switch-statement-in-java/
*/ 
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // Create scanner to get user input
        Scanner scanner = new Scanner(System.in);

        // Create WordAnalyzer object to read PDF files
        WordAnalyzer analyzer = new WordAnalyzer();

        // Controls whether the program continues running
        boolean running = true;

        // Display program title
        System.out.println("======================================");
        System.out.println("        PDF TEXT ANALYZER");
        System.out.println("======================================");

        // Continue displaying the menu until the user exits
        while (running) {

            // Display the main menu options
            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Analyze a PDF file");
            System.out.println("2. ");
            System.out.println("3. ");
            System.out.println("4. Exit");
            System.out.println("===============================");

            System.out.print("Enter your choice: ");

            int choice;

            // Check that the user enters a valid number
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter a number.");
                continue;
            }

            // Perform an action based on the user's choice
            switch (choice) {

                // Case 1: Read and analyze a PDF file
                case 1:
                    System.out.print("Enter PDF file path: ");
                    String pdfPath = scanner.nextLine();

                    // Create a new AVL tree to store PDF words
                    PDFAnalyzerTree tree = new PDFAnalyzerTree();

                    try {
                        // Read the PDF and insert its words into the tree
                        analyzer.readPDF(pdfPath, tree);

                        // Display the words in alphabetical order
                        System.out.println("\n========== ANALYSIS RESULTS ==========");
                        System.out.println("Words in alphabetical order:");
                        tree.inorder();

                    } catch (Exception e) {
                        // Display an error if the PDF cannot be analyzed
                        System.out.println("Unable to analyze PDF: " + e.getMessage());
                    }
                    break;

                // Case 2: Exit the program
                case 2:
                    System.out.println("Thank you for using PDF Text Analyzer!");
                    running = false;
                    break;

                // Handle choices that are not available in the menu
                default:
                    System.out.println("Invalid choice. Please select 1 or 2.");
            }
        }

        // Close scanner after the program finishes
        scanner.close();
    }
}
