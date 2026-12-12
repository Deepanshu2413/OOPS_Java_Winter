// Problem 1.9: Classes and Objects
// Define a Book class with title and pages fields and a display() method, then instantiate two Book objects in main.

class BookItem {
    String title;
    int pages;
    void display() { System.out.println(title + " (" + pages + " pages)"); }
}
public class BookMain {
    public static void main(String[] args) {
        BookItem b1 = new BookItem(); b1.title = "Effective Java"; b1.pages = 412;
        BookItem b2 = new BookItem(); b2.title = "Clean Code"; b2.pages = 464;
        b1.display(); b2.display();
    }
}
