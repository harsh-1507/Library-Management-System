public class Faculty extends Member {
    private static final int MAX_ITEMS = 5;
    private static final int LOAN_DAYS = 30;

    // constructor
    public Faculty(String id, String name) {
        super(id, name);
    }

    // getters
    @Override
    public int getMaxItems() {
        return MAX_ITEMS;
    }

    @Override
    public int getLoanPeriod() {
        return LOAN_DAYS;
    }
}
