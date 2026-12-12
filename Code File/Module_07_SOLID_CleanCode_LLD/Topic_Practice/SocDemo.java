// Problem 7.8: Separation of Concerns
// Separate Model (Book), Service (LibraryService validation), and Repository (BookStore) layers.

record BookDto(String title) {}
class BookStore { void persist(BookDto b) { System.out.println("Stored " + b.title()); } }
class LibrarySvc {
    private final BookStore store = new BookStore();
    void add(BookDto b) { if (!b.title().isBlank()) store.persist(b); }
}
public class SocDemo { public static void main(String[] args) { new LibrarySvc().add(new BookDto("OOP")); } }
