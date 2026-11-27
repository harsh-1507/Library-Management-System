public class Student extends Member {
    private static final int MAX_ITEMS = 3;
    private static final int LOAN_DAYS = 14;

    //constructor
    public Student(String id, String name) {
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
