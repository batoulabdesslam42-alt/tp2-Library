package library;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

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
}
