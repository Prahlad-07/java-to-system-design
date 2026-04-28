/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package SystemDesign.LibraryManagement;

/*
 * Topic: Design a Library Management System.
 * Problem: Manage books, members, issue flow, return flow, and current availability using simple in-memory classes.
 * Core Entities: LibraryService, BookCopy, Member, LoanRecord, and CopyStatus.
 * Important 1: Separate catalog data from loan data so availability logic does not get mixed with member logic.
 * Important 2: In interviews, discuss due dates, fines, reservations, search by author/title, and multiple library branches as extensions.
 * Interview Focus: This problem is great for freshers because it checks object modeling, state transitions, and business rules.
 */
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class LibraryManagementDemo {
    public static void main(String[] args) {
        LibraryService libraryService = new LibraryService();
        libraryService.addBookCopy(new BookCopy("ISBN-101", "Effective Java", "COPY-1"));
        libraryService.addBookCopy(new BookCopy("ISBN-101", "Effective Java", "COPY-2"));
        libraryService.addBookCopy(new BookCopy("ISBN-102", "Clean Code", "COPY-3"));

        Member prahlad = new Member("M-1", "Prahlad");
        Member sonal = new Member("M-2", "Sonal");

        System.out.println("Available Effective Java copies: " + libraryService.availableCopiesForTitle("Effective Java"));

        libraryService.issueBook("COPY-1", prahlad)
                .ifPresent(record -> System.out.println("Issued: " + record));
        libraryService.issueBook("COPY-3", sonal)
                .ifPresent(record -> System.out.println("Issued: " + record));

        System.out.println("Available Effective Java copies after issue: " + libraryService.availableCopiesForTitle("Effective Java"));

        libraryService.returnBook("COPY-1");
        System.out.println("Available Effective Java copies after return: " + libraryService.availableCopiesForTitle("Effective Java"));
    }
}

class LibraryService {
    private final Map<String, BookCopy> copiesById = new LinkedHashMap<>();
    private final Map<String, LoanRecord> activeLoans = new LinkedHashMap<>();

    public void addBookCopy(BookCopy bookCopy) {
        copiesById.put(bookCopy.getCopyId(), bookCopy);
    }

    public Optional<LoanRecord> issueBook(String copyId, Member member) {
        BookCopy bookCopy = copiesById.get(copyId);
        if (bookCopy == null || bookCopy.getStatus() != CopyStatus.AVAILABLE) {
            return Optional.empty();
        }

        bookCopy.markIssued();
        LoanRecord loanRecord = new LoanRecord(member.getMemberId(), copyId, LocalDate.now(), LocalDate.now().plusDays(14));
        activeLoans.put(copyId, loanRecord);
        return Optional.of(loanRecord);
    }

    public void returnBook(String copyId) {
        BookCopy bookCopy = copiesById.get(copyId);
        if (bookCopy == null) {
            return;
        }

        activeLoans.remove(copyId);
        bookCopy.markAvailable();
        System.out.println("Returned copy: " + copyId);
    }

    public List<String> availableCopiesForTitle(String title) {
        List<String> availableCopies = new ArrayList<>();
        for (BookCopy bookCopy : copiesById.values()) {
            if (bookCopy.getTitle().equals(title) && bookCopy.getStatus() == CopyStatus.AVAILABLE) {
                availableCopies.add(bookCopy.getCopyId());
            }
        }
        return availableCopies;
    }
}

class BookCopy {
    private final String isbn;
    private final String title;
    private final String copyId;
    private CopyStatus status = CopyStatus.AVAILABLE;

    BookCopy(String isbn, String title, String copyId) {
        this.isbn = isbn;
        this.title = title;
        this.copyId = copyId;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getCopyId() {
        return copyId;
    }

    public CopyStatus getStatus() {
        return status;
    }

    public void markIssued() {
        status = CopyStatus.ISSUED;
    }

    public void markAvailable() {
        status = CopyStatus.AVAILABLE;
    }
}

class Member {
    private final String memberId;
    private final String name;

    Member(String memberId, String name) {
        this.memberId = memberId;
        this.name = name;
    }

    public String getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }
}

class LoanRecord {
    private final String memberId;
    private final String copyId;
    private final LocalDate issueDate;
    private final LocalDate dueDate;

    LoanRecord(String memberId, String copyId, LocalDate issueDate, LocalDate dueDate) {
        this.memberId = memberId;
        this.copyId = copyId;
        this.issueDate = issueDate;
        this.dueDate = dueDate;
    }

    @Override
    public String toString() {
        return "LoanRecord{"
                + "memberId='" + memberId + '\''
                + ", copyId='" + copyId + '\''
                + ", issueDate=" + issueDate
                + ", dueDate=" + dueDate
                + '}';
    }
}

enum CopyStatus {
    AVAILABLE,
    ISSUED
}
