/*
This will be the superclass that both Textbook and Novel classes inherit some
base variables from
*/
package publications;

public class Publication {
    // Declares base variables to be used in subclasses later on
    protected String title;
    protected int totalPages;
    
    // Creates a new Publication obj
    public Publication(String title, int totalPages) {
       this.title = title;
       this.totalPages = totalPages;
    }
    
    // Returns a String containing data about Publication obj
    public String toString() {
        return "Title: " + title + "; Total Pages: " + totalPages;
    }
}
