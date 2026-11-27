public class Staff extends Member {
    private static final int MAX_ITEMS = 4;
    private static final int LOAN_DAYS = 21;

    //constructor
    public Staff(String id, String name) {
        super(id, name);
    }

    //getters
    @Override
    public int getMaxItems() {
        return MAX_ITEMS;
    }

    @Override
    public int getLoanPeriod() {
        return LOAN_DAYS;
    }
}
