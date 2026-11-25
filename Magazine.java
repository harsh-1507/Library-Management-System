public class Magazine extends LibraryItem implements Borrowable {
    private String issue;
    private static final int FINE_RATE = 1;

    public Magazine(String id, String title, String issue) {
        super(id, title);
        this.issue = issue;
    }
    public String getIssue() {
        return issue;
    }
    
    @Override
    public int getFineRate() {
        return FINE_RATE;
    }

    @Override
    public String getType() {
        return "MAGAZINE";
    }
}
