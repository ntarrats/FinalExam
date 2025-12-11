/*******************************************************************************
 * Author: Nicolas Tarrats
 * Filename: FinalExam.java
 * Class: CSC-101-611
 * Purpose: Display the contents of 2 "bookshelves" (objects inside arrays)
 * 
 * Pseudocode--
 * Create Novel bookshelf named "novelBookShelf"
 * Populate novelBookShelf with 3 books
 * Create Textbook bookshelf named "textBookShelf"
 * Populate textBookShelf with 3 books
 * Use for loops + toString() method to print information about
 *      objects inside novelBookShelf and textBookShelf
*******************************************************************************/
package finalexam;
import publications.*;

public class FinalExam {
    public static void main(String[] args) {
        
        // Declares and initializes a Textbook array which contains
        // 3 Textbook objects
        Textbook[] textBookShelf = new Textbook[] {
            new Textbook(12, "Intro to Python", 500),
            new Textbook(23, "Design Algorithms", 543),
            new Textbook(10, "Cybersecurity 101", 675)
        };
        
        // Declares and initializes a Novel array which contains
        // 3 Novel objects
        Novel[] novelBookShelf = new Novel[] {
            new Novel("Science Fiction", "Star Trek", 150),
            new Novel("Historical Fiction", "Civil War II", 500),
            new Novel("Fantasy", "Avatar", 750)
        };

        // Prints information about objects in novelBookShelf array
        System.out.println("Below is a list of your current Novels.");
        for (Novel nBooks:novelBookShelf) {
            System.out.println(nBooks.toString());
        }
        
        // Prints information about objects in textBookShelf array
        System.out.println("\nBelow is a list of your current Textbooks.");
        for (Textbook tBooks:textBookShelf) {
            System.out.println(tBooks.toString());
        }
    }
}
