package org.example.lab1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LibraryTest {   Library library;
    Member member;
    Book book1;
    Book book2;
    Book book3;

    @BeforeEach
    void setup() {
        library = new Library();
        member = new Member("Nixon");
        book1 = new Book("One Piece", "Eiichiro Oda");
        book2 = new Book("Naruto", "Masashi Kishimoto");
        book3 = new Book("Dragon Ball", "Akira Toriyama");
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);
        library.registerMember(member);
    }
    /*Borrowing a Book
 Test that calling the borrow() method on a book changes its state to “borrowed.” Ensure the isBorrowed() method returns true after borrowing.*/
    @Test
    @Order(1)
    void test1(){
        assertFalse(book1.isBorrowed());
        book1.borrow();
        assertTrue(book1.isBorrowed());
    }
    /*Borrowing an Already Borrowed Book
     Test that if you try to borrow a book that is already borrowed, an IllegalStateException is thrown.*/
    @Test
    @Order(2)
    // Borrowing an Already Borrowed Book
    void test2() {
        assertFalse(book1.isBorrowed());
        book1.borrow();
        assertTrue(book1.isBorrowed());
        IllegalStateException e = assertThrows(IllegalStateException.class, book1::borrow);
        assertEquals("Book already borrowed", e.getMessage());
        // book1.borrow();
        //
        //        assertThrows(IllegalStateException.class, () -> {
        //            book1.borrow();
        //        });
    }

    //Returning a Book
    // Test that calling the returnBook() method on a borrowed book changes its state to “not borrowed.” After returning, isBorrowed() should return false.
    @Test
    @Order(3)
    void test3(){
        assertFalse(book1.isBorrowed());
        book1.borrow();
        assertTrue(book1.isBorrowed());
        book1.returnBook();
        assertFalse(book1.isBorrowed());
    }

    //Returning a Book That Was Not Borrowed
    // Test that calling returnBook() on a book that hasn’t been borrowed throws an IllegalStateException.

@Test
@Order(4)
    // Borrowing an Already Borrowed Book
void test4() {
    assertFalse(book1.isBorrowed());


    IllegalStateException e = assertThrows(IllegalStateException.class, book1::returnBook);
    assertEquals("Book was not borrowed", e.getMessage());
    // book1.borrow();
    //
    //        assertThrows(IllegalStateException.class, () -> {
    //            book1.returnBook();
    //        });
}

//Member Borrowing Limit
// Test that a Member can successfully borrow books up to the limit of 3. The getBorrowedBooks() method should correctly track the number of borrowed books.

    @Test
        // Member Borrowing Limit
    void test5() {
        assertEquals(0, member.getBorrowedBooks());
        member.borrowBook();
        assertEquals(1, member.getBorrowedBooks());
        member.borrowBook();
        assertEquals(2, member.getBorrowedBooks());
        member.borrowBook();
        assertEquals(3, member.getBorrowedBooks());
    }

//Exceeding Borrow Limit
// Test that if a member tries to borrow a fourth book, an IllegalStateException is thrown indicating the limit has been reached.
@Test
// Exceeding Borrow Limit
void test6() {
    assertEquals(0, member.getBorrowedBooks());
    member.borrowBook();
    assertEquals(1, member.getBorrowedBooks());
    member.borrowBook();
    assertEquals(2, member.getBorrowedBooks());
    member.borrowBook();
    assertEquals(3, member.getBorrowedBooks());
    IllegalStateException e = assertThrows(IllegalStateException.class, member::borrowBook);
    assertEquals("Cannot borrow more than 3 books", e.getMessage());
}
//Returning a Book by Member
// Test that a member who has borrowed books can return a book, reducing the count of borrowed books by one.

    @Test
        // Returning a Book by Member
    void test7() {
        assertEquals(0, member.getBorrowedBooks());
        member.borrowBook();
        assertEquals(1, member.getBorrowedBooks());
        member.returnBook();
        assertEquals(0, member.getBorrowedBooks());
    }
    //Returning a Book When Member Has None Borrowed
    // Test that if a member with zero borrowed books tries to return a book, an IllegalStateException is thrown.

    @Test
        // Returning a Book When Member Has None Borrowed
    void test8() {
        assertEquals(0, member.getBorrowedBooks());
        IllegalStateException e = assertThrows(IllegalStateException.class, member::returnBook);
        assertEquals("No books to return", e.getMessage());
    }
    //Finding a Book in the Library
    // Test that the findBook(String title) method returns the correct Book object when the title matches (case-insensitive), and returns null if no book is found
    @Test
    // Finding a Book in the Library
    void test9() {
        assertEquals(book1.getTitle(), library.findBook(book1.getTitle()).getTitle());
        assertEquals(book2, library.findBook(book2.getTitle()));
        assertNull(library.findBook("Pokemon"));
    }

    //Checking Book Availability in Library
    // Test that isBookAvailable(String title) returns true if the book exists and is not borrowed, and returns false if the book does not exist or is currently borrowed.

    @Test
        // Checking Book Availability in Library
    void test10() {
        assertTrue(library.isBookAvailable(book1.getTitle()));
        book1.borrow();
        assertFalse(library.isBookAvailable(book1.getTitle()));
        assertFalse(library.isBookAvailable("Pokemon"));
    }
    //Counting Available Books Using LibraryUtils
    // Test that the method countAvailableBooks(Library library) accurately counts the number of books that are not currently borrowed.
    @Test
    // Counting Available Books Using LibraryUtils
    void test11() {
        assertEquals(3, LibraryUtils.countAvailableBooks(library));
        book1.borrow();
        assertEquals(2, LibraryUtils.countAvailableBooks(library));
    }
}