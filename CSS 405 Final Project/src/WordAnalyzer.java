/* Tasnema Mustafa
File: WordAnalyzer.java
 */

// imports for the class file
import java.io.File;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument; // to help read a PDF file
import org.apache.pdfbox.text.PDFTextStripper; // to help get each word from a PDF file

// initialize the class
public class WordAnalyzer {
    // reading the PDF function
    public void readPDF(String pdfFile, PDFAnalyzerTree tree) {
        try { // try-catch to check if the file can be read/opened
            PDDocument document = PDDocument.load(new File(pdfFile)); // creates the file object

            // extracts the PDF into plain text for it to be read
            PDFTextStripper pdfStripper = new PDFTextStripper();
            String text = pdfStripper.getText(document);

            document.close(); // close the document after being read and stripped

            // splits where a number or letter/word isn't (such as spaces, punctuation, etc.)
            String[] words = text.split("[^a-zA-Z0-9]+");

            // for-loop to check every word and split it, adding it to the tree
            for (String word : words) {
                if (!word.isEmpty()) {
                    tree.insert(word.toLowerCase());
                }
            }

        } catch (IOException e) { // catch error
            System.out.println("Error reading PDF: " + e.getMessage());
        }
    }
}

/* Sources:
https://www.baeldung.com/java-pdf-file-read
https://www.geeksforgeeks.org/java/java-program-to-extract-content-from-a-pdf/
https://blog.idrsolutions.com/working-with-pdf-files-in-java/
 */
