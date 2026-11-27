import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;

public class Library {
    private Map<String, LibraryItem> items;
    private Map<String, Member> members;
    private List<Loan> loans;
    private int today;

    // constructor
    public Library() {
        items = new HashMap<>();
        members = new HashMap<>();
        loans = new ArrayList<>();
        today = 0;
    }

    // add item in library
    public void addItem(LibraryItem item) {
        items.put(item.getId(), item);
    }

    // add member in library
    public void addMember(Member member) {
        members.put(member.getId(), member);
    }

    // borrow an item
    public int borrow(String memberId, String itemId) {
        Member member = members.get(memberId);
        if (member == null) {throw new MemberNotFoundException("member " + memberId + " not found");}

        
        LibraryItem item = items.get(itemId);

        if (item == null) {
            throw new ItemNotFoundException("item " + itemId + " not found");
        }

        // check item can be borrowed or not
        if (!(item instanceof Borrowable)) {
            throw new ItemNotAvailableException(itemId + " cannot be borrowed");
        }

        // check whether item is already on loan
        if (getLoanForItem(itemId) != null) {
            throw new ItemNotAvailableException(itemId + " is on loan");
        }

        // count current loans of this member
        int count = 0;

        for (Loan loan : loans) {
            if (loan.getMember().getId().equals(memberId)) {
                count++;
            }
        }

        // check borrowing limit
        if (count >= member.getMaxItems()) {
            throw new BorrowLimitExceededException(memberId + " has reached the limit of "+ member.getMaxItems());
        }

        // create and store the loan
        Loan loan = new Loan(item, member, today);
        loans.add(loan);

        return loan.getDueDay();
    }

    // return an item and calculate fine
    public int returnItem(String itemId) {

        Loan foundLoan = getLoanForItem(itemId);

        if (foundLoan == null) {
            
            if (!items.containsKey(itemId)) {
                throw new ItemNotFoundException("item " + itemId + " not found");
            }

            throw new ItemNotOnLoanException(itemId + " is not on loan");
        }

        int fine = foundLoan.getFine(today);

        // remove the loan after returning the item
        loans.remove(foundLoan);

        return fine;
    }

    // move library days
    public int advance(int days) {
        today += days;
        return today;
    }

    // search item by title
    public List<LibraryItem> search(String text) {

        List<LibraryItem> result = new ArrayList<>();

        for (LibraryItem item : items.values()) {
            if (item.getTitle().toLowerCase().contains(text.toLowerCase())) {
                result.add(item);
            }
        }

        // sort by title
        result.sort(Comparator.comparing(LibraryItem::getTitle));
        return result;
    }

    // get all current loans of a member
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

        // sort by due day first,then item id
        result.sort(Comparator.comparingInt(Loan::getDueDay).thenComparing(loan -> loan.getItem().getId()));
        return result;
    }

    // get all overdue loans
    public List<Loan> overdueLoans() {
        List<Loan> result = new ArrayList<>();
        for (Loan loan : loans) {
            if (loan.isOverdue(today)) {
                result.add(loan);
            }
        }

        // sort
        result.sort(Comparator.comparingInt((Loan loan) -> loan.getDaysLate(today)).reversed().thenComparing(loan -> loan.getItem().getId()));
        return result;
    }

    // get all items sorted by item id
    public List<LibraryItem> inventory() {
        List<LibraryItem> result = new ArrayList<>(items.values());
        result.sort(Comparator.comparing(LibraryItem::getId));
        return result;
    }

    // find loan for an item
    public Loan getLoanForItem(String itemId) {

        for (Loan loan : loans) {
            if (loan.getItem().getId().equals(itemId)) {
                return loan;
            }
        }

        return null;
    }

    // get current day
    public int getToday() {
        return today;
    }
}
