package library;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import java.util.List;
public class LibraryTest {

@Test
public void testBookCreation() {
    Book book = new Book("12345", "Java", 2024);

    assertEquals("12345", book.getIsbn());
    assertEquals("Java", book.getTitle());
    assertEquals(2024, book.getYear());
}

@Test
public void testLoanDueDate() {
    Member member = new Member("M01", "Ahmed");
    Book book = new Book("12345", "Java", 2024);
    Copy copy = new Copy("C01", book);

    Loan loan = new Loan(member, copy, LocalDate.of(2026, 1, 1));

    assertEquals(LocalDate.of(2026, 1, 15), loan.getDueDate());
    assertTrue(loan.isOpen());
}
@Test
public void testLendAndReturnCopy() {
Library library = new Library();

Member member = new Member("M02", "Sara");
Book book = new Book("67890", "Java Basics", 2025);
Copy copy = new Copy("C02", book);

library.registerMember(member);
library.registerBook(book);
library.registerCopy(copy);

Loan loan = library.lendCopy(member, copy, LocalDate.now());

assertFalse(copy.isAvailable());
assertTrue(loan.isOpen());

library.returnCopy(loan, LocalDate.now());

assertTrue(copy.isAvailable());
assertFalse(loan.isOpen());
}
@Test
public void testCannotLendUnavailableCopy() {
Library library = new Library();

Member member = new Member("M03", "Ali");
Book book = new Book("11111", "Java", 2025);
Copy copy = new Copy("C03", book);

library.registerMember(member);
library.registerCopy(copy);

library.lendCopy(member, copy, LocalDate.now());

assertThrows(IllegalStateException.class, () -> {
    library.lendCopy(member, copy, LocalDate.now());
});
}
@Test
public void testLoanLate() {
Member member = new Member("M04", "Sara");
Book book = new Book("22222", "Java", 2025);
Copy copy = new Copy("C04", book);

LocalDate startDate = LocalDate.of(2026, 1, 1);
Loan loan = new Loan(member, copy, startDate);

assertFalse(loan.isLate(LocalDate.of(2026, 1, 15)));
assertTrue(loan.isLate(LocalDate.of(2026, 1, 16)));
}
@Test
public void testBooksEquality() {
Book book1 = new Book("12345", "Java", 2024);
Book book2 = new Book("12345", "Java Advanced", 2025);
Book book3 = new Book("67890", "Python", 2024);

assertEquals(book1, book2);
assertNotEquals(book1, book3);
}
@Test
public void testCannotLendToUnregisteredMember() {
Library library = new Library();

Member member = new Member("M05", "Ahmed");
Book book = new Book("33333", "Java", 2025);
Copy copy = new Copy("C05", book);

library.registerCopy(copy);

assertThrows(IllegalArgumentException.class, () -> {
    library.lendCopy(member, copy, LocalDate.now());
});
}
@Test
public void testCannotLendUnregisteredCopy() {
Library library = new Library();

Member member = new Member("M06", "Sara");
Book book = new Book("44444", "Java", 2025);
Copy copy = new Copy("C06", book);

library.registerMember(member);

assertThrows(IllegalArgumentException.class, () -> {
    library.lendCopy(member, copy, LocalDate.now());
});
}
@Test
public void testSearchByTitle() {
Library library = new Library();

Book book1 = new Book("123", "Java Programming", 2024);
Book book2 = new Book("456", "Python Basics", 2023);
Book book3 = new Book("789", "Advanced Java", 2025);

library.registerBook(book1);
library.registerBook(book2);
library.registerBook(book3);

List<Book> result = library.searchByTitle("java");

assertEquals(2, result.size());
assertTrue(result.contains(book1));
assertTrue(result.contains(book3));
}
@Test
public void testSearchByTitleCaseInsensitive() {
    Library library = new Library();

    Book book = new Book("999", "Java Programming", 2024);

    library.registerBook(book);

    List<Book> result = library.searchByTitle("JAVA");

    assertEquals(1, result.size());
    assertTrue(result.contains(book));
}
}
