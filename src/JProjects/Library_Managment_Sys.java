package JProjects;
import java.util.ArrayList;



class Book {
    private int bookId;
    private String title;
    private String author;
    private boolean isAvailable;

    Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isAvailable = true;
    }

    int getBookId() {
        return this.bookId;
    }

    boolean isAvailable() {
        return this.isAvailable;
    }

    void setAvailable(boolean available) {
        this.isAvailable = available;
    }

    void displayBookInfo() {
        System.out.println("BookId: " + this.bookId);
        System.out.println("Title: " + this.title);
        System.out.println("Author: " + this.author);
        System.out.println("Is Available: " + this.isAvailable);
    }
}

class User {
    private int userId;
    private String name;

    User(int userId, String name) {
        this.userId = userId;
        this.name = name;
    }

    int getUserId() {
        return this.userId;
    }

    String getName() {
        return this.name;
    }

    void displayUserInfo() {
        System.out.println("Name: " + this.name);
        System.out.println("User Id: " + this.userId);
    }
}

class Library {
    private ArrayList<Book> books;
    private ArrayList<User> users;

    public Library() {
        books = new ArrayList<>();
        users = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully.");
    }

    public void addUser(User user) {
        users.add(user);
        System.out.println("User added successfully.");
    }

    public Book searchBookById(int bookId) {
        for (Book book : books) {
            if (book.getBookId() == bookId) {
                return book;
            }
        }
        return null;
    }

    public User searchUserById(int userId) {
        for (User user : users) {
            if (user.getUserId() == userId) {
                return user;
            }
        }
        return null;
    }

    public void issueBook(int bookId, int userId) {
        Book book = searchBookById(bookId);
        User user = searchUserById(userId);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        if (user == null) {
            System.out.println("User not found.");
            return;
        }

        if (!book.isAvailable()) {
            System.out.println("Book is already issued.");
            return;
        }

        book.setAvailable(false);
        System.out.println("Book issued successfully to " + user.getName());
    }

    public void returnBook(int bookId) {
        Book book = searchBookById(bookId);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        if (book.isAvailable()) {
            System.out.println("Book is already available.");
            return;
        }

        book.setAvailable(true);
        System.out.println("Book returned successfully.");
    }

    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        for (Book book : books) {
            book.displayBookInfo();
            System.out.println("------------------");
        }
    }

    public void displayAllUsers() {
        if (users.isEmpty()) {
            System.out.println("No users available.");
            return;
        }

        for (User user : users) {
            user.displayUserInfo();
            System.out.println("------------------");
        }
    }
}

public class Library_Managment_Sys {
    public static void main(String[] args) {
        Library library = new Library();

        Book b1 = new Book(101, "Java Basics", "James Gosling");
        Book b2 = new Book(102, "Python Basics", "Guido van Rossum");

        User u1 = new User(1, "Fenil");

        library.addBook(b1);
        library.addBook(b2);
        library.addUser(u1);

        library.displayAllBooks();

        library.issueBook(101, 1);

        library.displayAllBooks();

        library.returnBook(101);

        library.displayAllBooks();
    }
}