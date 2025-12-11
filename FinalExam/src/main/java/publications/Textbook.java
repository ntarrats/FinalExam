
package publications;
// Uses extends method to pull variables from Publication class
public class Textbook extends Publication {
    private int numberChapters;
    
    // Creates a new Textbook obj
    public Textbook(int numberChapters, String title, int totalPages) {
        super(title, totalPages);
        this.numberChapters = numberChapters;
    }
    
    // Returns a String containing data about Textbook obj
    public String toString() {
        return super.toString() + "; # of Chapters: " + numberChapters;
    }
}
