import java.util.*;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner sc = new Scanner(System.in);

        // Read commands until input ends
        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            if (line.trim().isEmpty()) {
                continue;
            }
            try {
                execute(library, line);
            }
            catch (RuntimeException e) {
                System.out.println("ERROR " + e.getMessage());
            }
        }
        sc.close();
    }

    // Execute one command
    private static void execute(Library library, String line) {

        String[] parts = line.split("\\|", -1);

        String command = parts[0];

        switch (command) {

            // Add a book
            case "ADD_BOOK": {
                Book book = new Book(parts[1],parts[2],parts[3]);
                library.addItem(book);
                System.out.println("OK");
                break;
            }

            // Add a magazine
            case "ADD_MAGAZINE": {
                Magazine magazine = new Magazine(parts[1],parts[2],parts[3]);
                library.addItem(magazine);
                System.out.println("OK");
                break;
            }

            // Add a reference book
            case "ADD_REFERENCE": {
                ReferenceBook reference = new ReferenceBook(parts[1],parts[2],parts[3]);
                library.addItem(reference);
                System.out.println("OK");
                break;
            }

            // Add a member
            case "ADD_MEMBER": {
                String id = parts[1];
                String name = parts[2];
                String type = parts[3];
                Member member;

                switch (type) {
                    case "STUDENT":
                        member = new Student(id, name);
                        break;

                    case "STAFF":
                        member = new Staff(id, name);
                        break;

                    case "FACULTY":
                        member = new Faculty(id, name);
                        break;

                    default:
                        throw new IllegalArgumentException("Invalid member type");
                }
                library.addMember(member);
                System.out.println("OK");
                break;
            }

            // Borrow an item
            case "BORROW": {
                int dueDay = library.borrow(parts[1],parts[2]);
                System.out.println("OK due on day " + dueDay);
                break;
            }

            // Return an item
            case "RETURN": {
                int fine = library.returnItem(parts[1]);
                System.out.println("OK fine " + fine);
                break;
            }

            // Advance simulated time
            case "ADVANCE": {
                int days = Integer.parseInt(parts[1]);
                int today = library.advance(days);
                System.out.println("OK today is day " + today);
                break;
            }

            // Search items by title
            case "SEARCH": {
                List<LibraryItem> results =
                    library.search(parts[1]);
                if (results.isEmpty()) {
                    System.out.println("NONE");
                }
                else {
                    for (LibraryItem item : results) {
                        System.out.println(item.getId() + "|" +item.getType() + "|" +item.getTitle());
                    }
                }
                break;
            }

            // Show current loans of a member
            case "LOANS": {
                List<Loan> results =
                    library.loansOf(parts[1]);
                if (results.isEmpty()) {
                    System.out.println("NONE");
                }
                else {
                    for (Loan loan : results) {

                        System.out.println(
                            loan.getItem().getId() + "|" +
                            loan.getItem().getTitle() + "|" +
                            loan.getDueDay()
                        );
                    }
                }

                break;
            }

            // Show all overdue loans
            case "OVERDUE": {
                List<Loan> results = library.overdueLoans();
                if (results.isEmpty()) {
                    System.out.println("NONE");
                }
                else {
                    for (Loan loan : results) {

                        System.out.println(
                            loan.getItem().getId() + "|" +
                            loan.getMember().getId() + "|" +
                            loan.getDaysLate(library.getToday()) + "|" +
                            loan.getFine(library.getToday())
                        );
                    }
                }

                break;
            }

            // Show complete inventory
            case "INVENTORY": {
                List<LibraryItem> results = library.inventory();
                if (results.isEmpty()) {
                    System.out.println("NONE");
                }
                else {
                    for (LibraryItem item : results) {

                        String status;

                        if (!(item instanceof Borrowable)) {
                            status = "NOT_BORROWABLE";
                        }
                        else {
                            Loan loan =
                                library.getLoanForItem(item.getId());

                            if (loan == null) {
                                status = "AVAILABLE";
                            }
                            else {
                                status = "ON_LOAN|" +
                                    loan.getMember().getId();
                            }
                        }

                        System.out.println(item.getId() + "|" +item.getType() + "|" +status);
                    }
                }
                break;
            }

            default:
                System.out.println("ERROR Unknown command");
        }
    }
}
