// Module 7 — Class Lab Q3: Coding - Design a Library Management System
// CodeChef URL: https://www.codechef.com/practice/course/lld/LLDFND/problems/LLDPROB12
// Copy-Paste Note: Submit entire file directly on CodeChef without renaming any class.

import java.util.*;

class Codechef {
    public static void main(String[] args) {
        Library lib = new Library();
        Book b1 = new Book("B1");
        Book b2 = new Book("B2");
        lib.addBook(b1);
        lib.addBook(b2);

        Member m = new Member("M1");
        m.issueBook(b1);
        m.returnBook(b1);
    }
}

class Book {
    private String id;
    private boolean issued;
    private Member issuedTo;

    public Book(String id) {
        this.id = id;
        this.issued = false;
    }

    public String getId() { return id; }
    public boolean isIssued() { return issued; }
    public Member getIssuedTo() { return issuedTo; }

    public void assignTo(Member m) {
        this.issued = true;
        this.issuedTo = m;
    }

    public void release() {
        this.issued = false;
        this.issuedTo = null;
    }
}

class Member {
    private String id;

    public Member(String id) {
        this.id = id;
    }

    public void issueBook(Book book) {
        if (book == null || book.isIssued()) return;
        book.assignTo(this);
        System.out.println("Book " + book.getId() + " issued to " + id);
    }

    public void returnBook(Book book) {
        if (book == null || !book.isIssued()) return;
        if (book.getIssuedTo() != this) return;
        book.release();
        System.out.println("Book " + book.getId() + " returned");
    }
}

class Library {
    private List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        if (book != null) books.add(book);
    }

    public List<Book> getBooks() { return books; }
}
