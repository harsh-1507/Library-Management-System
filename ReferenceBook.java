public class ReferenceBook extends LibraryItem {
    private String author;

    //constructor
    public ReferenceBook(String id, String title, String author) {
        super(id, title);
        this.author = author;
    }

    //getters
    public String getAuthor() {
        return author;
    }
    @Override
    public String getType() {
        return "REFERENCE";
    }
}
