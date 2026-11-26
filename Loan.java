public class Loan {
    private LibraryItem item;
    private Member member;
    private int borrowDay;
    private int dueDay;
    public Loan(LibraryItem item, Member member, int borrowDay) {
        this.item = item;
        this.member = member;
        this.borrowDay = borrowDay;
        this.dueDay = borrowDay + member.getLoanPeriod();
    }

    public LibraryItem getItem() {
        return item;
    }

    public Member getMember() {
        return member;
    }

    public int getBorrowDay() {
        return borrowDay;
    }

    public int getDueDay() {
        return dueDay;
    }

    public int getDaysLate(int today) {
        return Math.max(0, today - dueDay);
    }
    
    public boolean isOverdue(int today) {
        return today > dueDay;
    }

    public int getFine(int today) {
        int daysLate = getDaysLate(today);
        Borrowable borrowable = (Borrowable) item;
        return daysLate * borrowable.getFineRate();
    }
}
