/*
 * I certify that the Java code I am submitting is all my own work.
 * None of the code is copied from any source or any person.
 * I did not use AI to generate the code for my program.
 * Signed: Tasnema Mustafa
 * Date: 12/14/2026
 */
/*
 * Author Tasnema Mustafa
 * Date: 12/14/2026
 * Class: CSS405
 * Assignment: Group Final Project
 * File Name: WordAnalyzer.java
 * Description:  Analyze a PDF file and insert the words to the Tree1
 */

// imports for the class file


// imports for the class file
import java.io.File;
import java.io.IOException;

import org.apache.pdfbox.Loader; // loads the PDF
import org.apache.pdfbox.pdmodel.PDDocument; // to help read a PDF file
import org.apache.pdfbox.text.PDFTextStripper; // to help get each word from a PDF file

// initialize the class
public class WordAnalyzer {

    // reading the PDF function
    public boolean readPDF(String pdfFile, PDFAnalyzerTree tree) {

        try { // try-catch to check if the file can be read/opened

            File file = new File(pdfFile);

            // debugging statements to ensure file exists
            System.out.println("Attempting to open:");
            System.out.println(file.getAbsolutePath());
            System.out.println("Exists: " + file.exists());

            if (!file.exists()) {
                return false;
            }

            PDDocument document = Loader.loadPDF(file); // creates the file object

            // extracts the PDF into plain text for it to be read
            PDFTextStripper pdfStripper = new PDFTextStripper();

            String text = pdfStripper.getText(document);

            // show how much text was extracted
            System.out.println("Characters extracted: "
                    + text.length());

            document.close(); // close the document after being read and stripped

            // splits where a number or letter/word isn't
            // (such as spaces, punctuation, etc.)
            String[] words = text.split("[^a-zA-Z0-9]+");

            // display number of words found
            System.out.println("Words found: "
                    + words.length);

            // for-loop to check every word and split it,
            // adding it to the tree
            for (String word : words) {

                if (!word.isEmpty()) {

                    tree.insert(word.toLowerCase());
                }
            }

            return true;

        } catch (IOException e) { // catch error

            System.out.println("Error reading PDF:");
            e.printStackTrace();

            return false;
        }
    }
}

/* Referneces:
https://www.baeldung.com/java-pdf-file-read
https://www.geeksforgeeks.org/java/java-program-to-extract-content-from-a-pdf/
https://blog.idrsolutions.com/working-with-pdf-files-in-java/
 */
