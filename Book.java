public class Book extends LibraryItem implements Borrowable {
    private String author;
    private static final int FINE_RATE = 2;

    // constructor
    public Book(String id, String title, String author) { 
        super(id, title);
        this.author = author;
    }

    //getters
    @Override
    public String getType() {
        return "BOOK";
    }

    @Override
    public int getFineRate() {
        return FINE_RATE;
    }

    public String getAuthor() {
        return author;
    }
}
