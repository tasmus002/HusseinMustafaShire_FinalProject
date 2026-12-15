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

        Scanner scanner = new Scanner(System.in);
        WordAnalyzer analyzer = new WordAnalyzer();

        // Holds the most recently analyzed PDF (null until one is loaded)
        PDFAnalyzerTree tree = null;

        boolean running = true;

        System.out.println("======================================");
        System.out.println("        PDF TEXT ANALYZER");
        System.out.println("======================================");

        while (running) {

            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Analyze a PDF file");
            System.out.println("2. Show top three most used words");
            System.out.println("3. Show all words in alphabetical order");
            System.out.println("4. Exit");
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

                // Case 1: Read a PDF and store its words in a new tree
                case 1:
                    System.out.print("Enter PDF file path: ");
                    String pdfPath = scanner.nextLine();

                    PDFAnalyzerTree newTree = new PDFAnalyzerTree();

                    try {
                        analyzer.readPDF(pdfPath, newTree);
                        tree = newTree; // only replace the old tree if reading succeeded
                        System.out.println("PDF analyzed successfully!");
                    } catch (Exception e) {
                        System.out.println("Unable to analyze PDF: " + e.getMessage());
                    }
                    break;

                // Case 2: Top three most used words
                case 2:
                    if (tree == null) {
                        System.out.println("Please analyze a PDF first (option 1).");
                    } else {
                        System.out.println("\n===== TOP 3 MOST USED WORDS =====");
                        tree.reportTopThreeFrequentWords();
                    }
                    break;

                // Case 3: All words in alphabetical order
                case 3:
                    if (tree == null) {
                        System.out.println("Please analyze a PDF first (option 1).");
                    } else {
                        System.out.println("\n===== WORDS IN ALPHABETICAL ORDER =====");
                        tree.inorder();
                    }
                    break;

                // Case 4: Exit
                case 4:
                    System.out.println("Thank you for using PDF Text Analyzer!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice. Please select 1-4.");
            }
        }

        scanner.close();
    }
}
