import java.util.*;

public class Library {
    private Map<String, LibraryItem> items;
    private Map<String, Member> members;
    private List<Loan> loans;
    private int today;

    // Constructor
    public Library() {
        items = new HashMap<>();
        members = new HashMap<>();
        loans = new ArrayList<>();
        today = 0;
    }

    // Add an item to the library
    public void addItem(LibraryItem item) {
        items.put(item.getId(), item);
    }

    // Add a member to the library
    public void addMember(Member member) {
        members.put(member.getId(), member);
    }

    // Borrow an item
    public int borrow(String memberId, String itemId) {

        // Check whether member exists
        Member member = members.get(memberId);

        if (member == null) {
            throw new MemberNotFoundException(
                    "member " + memberId + " not found");
        }

        // Check whether item exists
        LibraryItem item = items.get(itemId);

        if (item == null) {
            throw new ItemNotFoundException(
                    "item " + itemId + " not found");
        }

        // Check whether item can be borrowed
        if (!(item instanceof Borrowable)) {
            throw new ItemNotAvailableException(
                    itemId + " cannot be borrowed");
        }

        // Check whether item is already on loan
        if (getLoanForItem(itemId) != null) {
            throw new ItemNotAvailableException(
                    itemId + " is on loan");
        }

        // Count current loans of this member
        int count = 0;

        for (Loan loan : loans) {
            if (loan.getMember().getId().equals(memberId)) {
                count++;
            }
        }

        // Check borrowing limit
        if (count >= member.getMaxItems()) {
            throw new BorrowLimitExceededException(
                    memberId + " has reached the limit of "
                            + member.getMaxItems());
        }

        // Create and store the loan
        Loan loan = new Loan(item, member, today);
        loans.add(loan);

        return loan.getDueDay();
    }

    // Return an item and calculate its fine
    public int returnItem(String itemId) {

        Loan foundLoan = getLoanForItem(itemId);

        if (foundLoan == null) {
            // Check whether the item exists
            if (!items.containsKey(itemId)) {
                throw new ItemNotFoundException(
                        "item " + itemId + " not found");
            }

            throw new ItemNotOnLoanException(
                    itemId + " is not on loan");
        }

        int fine = foundLoan.getFine(today);

        // Remove the loan after returning the item
        loans.remove(foundLoan);

        return fine;
    }

    // Move the library's simulated time forward
    public int advance(int days) {
        today += days;
        return today;
    }

    // Search items by title (case-insensitive)
    public List<LibraryItem> search(String text) {

        List<LibraryItem> result = new ArrayList<>();

        for (LibraryItem item : items.values()) {
            if (item.getTitle().toLowerCase().contains(text.toLowerCase())) {
                result.add(item);
            }
        }

        // Sort by title
        result.sort(
                Comparator.comparing(LibraryItem::getTitle));

        return result;
    }

    // Get all current loans of a member
    public List<Loan> loansOf(String memberId) {

        if (!members.containsKey(memberId)) {
            throw new MemberNotFoundException(
                    "member " + memberId + " not found");
        }

        List<Loan> result = new ArrayList<>();

        for (Loan loan : loans) {
            if (loan.getMember().getId().equals(memberId)) {
                result.add(loan);
            }
        }

        // Sort by due day, then item ID
        result.sort(Comparator.comparingInt(Loan::getDueDay).thenComparing(loan -> loan.getItem().getId()));

        return result;
    }

    // Get all overdue loans
    public List<Loan> overdueLoans() {

        List<Loan> result = new ArrayList<>();

        for (Loan loan : loans) {
            if (loan.isOverdue(today)) {
                result.add(loan);
            }
        }

        // Most days late first, then item ID
        result.sort(Comparator.comparingInt((Loan loan) -> loan.getDaysLate(today)).reversed().thenComparing(loan -> loan.getItem().getId()));
        return result;
    }

    // Get all items sorted by item ID
    public List<LibraryItem> inventory() {

        List<LibraryItem> result = new ArrayList<>(items.values());

        result.sort(
                Comparator.comparing(LibraryItem::getId));

        return result;
    }

    // Find the active loan for an item
    public Loan getLoanForItem(String itemId) {

        for (Loan loan : loans) {
            if (loan.getItem().getId().equals(itemId)) {
                return loan;
            }
        }

        return null;
    }

    // Get current simulated day
    public int getToday() {
        return today;
    }
}
