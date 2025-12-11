
package publications;
// Uses extends method to pull variables from Publication class
public class Novel extends Publication {
    private String genre;
    
    // Creates a new Novel obj
    public Novel(String genre, String title, int totalPages) {
        super(title, totalPages);
        this.genre = genre;
    }
    
    // Returns a String containing data about Novel obj
    public String toString() {
        return super.toString() + "; Genre: " + genre;
    }
}
