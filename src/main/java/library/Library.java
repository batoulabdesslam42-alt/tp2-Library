package library;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Library {

private List<Book> books = new ArrayList<>();
private List<Copy> copies = new ArrayList<>();
private List<Member> members = new ArrayList<>();
private List<Loan> loans = new ArrayList<>();

public void registerBook(Book book) {
    if (!books.contains(book)) {
        books.add(book);
    }
}

public void registerCopy(Copy copy) {
    copies.add(copy);
}

public void registerMember(Member member) {
    members.add(member);
}

public Loan lendCopy(Member member, Copy copy, LocalDate date) {
    if (!members.contains(member)) {
        throw new IllegalArgumentException("Member not registered");
    }

    if (!copies.contains(copy)) {
        throw new IllegalArgumentException("Copy not registered");
    }

    if (!copy.isAvailable()) {
        throw new IllegalStateException("Copy not available");
    }

    Loan loan = new Loan(member, copy, date);
    copy.setAvailable(false);
    loans.add(loan);

    return loan;
}

public void returnCopy(Loan loan, LocalDate date) {
    if (!loans.contains(loan) || !loan.isOpen()) {
        throw new IllegalArgumentException("Invalid loan");
    }

    loan.setReturnDate(date);
    loan.getCopy().setAvailable(true);
}
public List<Book> searchByTitle(String keyword) {

List<Book> result = new ArrayList<>();

for (Book book : books) {

    if (book.getTitle().toLowerCase()
            .contains(keyword.toLowerCase())) {

        result.add(book);
    }
}

return result;
}
}
