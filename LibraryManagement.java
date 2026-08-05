import java.util.ArrayList;
import java.util.Scanner;

class User {
    private String userId;
    private String password;

    public User(String userId, String password) {
        this.userId = userId;
        this.password = password;
    }

    public boolean login(String userId, String password) {
        return this.userId.equals(userId) && this.password.equals(password);
    }
}

class Book {
    private int id;
    private String title;
    private String author;
    private boolean issued;
    
    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.issued = false;
    }

    public int getId() {
        return id;
    }

    public boolean isIssued() {
        return issued;
    }

    public void issueBook() {
        issued = true;
    }

    public void returnBook() {
        issued = false;
    }
    

    public String toString() {
        return "ID: " + id +
                ", Title: " + title +
                ", Author: " + author +
                ", Status: " + (issued ? "Issued" : "Available");
    }
    public void setTitle(String title) {
        this.title = title;
    }

   public void setAuthor(String author) {
       this.author = author;
   }
}

class Library {
    private ArrayList<Book> books = new ArrayList<>();
    

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully!");
    }
    
    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        for (Book book : books) {
            System.out.println(book);
        }
    }

    public void issueBook(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                if (!book.isIssued()) {
                    book.issueBook();
                    System.out.println("Book issued successfully.");
                } else {
                    System.out.println("Book is already issued.");
                }
                return;
            }
        }
        System.out.println("Book not found.");
    }

    public void returnBook(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                if (book.isIssued()) {
                    book.returnBook();
                    System.out.println("Book returned successfully.");
                } else {
                    System.out.println("Book was not issued.");
                }
                return;
            }
        }
        System.out.println("Book not found.");
 
    }
    
    public void deleteBook(int id) {
    for (int i = 0; i < books.size(); i++) {
        if (books.get(i).getId() == id) {
            books.remove(i);
            System.out.println("Book deleted successfully.");
            return;
        }
    }
    System.out.println("Book not found.");
}
public void displayAvailableBooks() {
    boolean found = false;

    for (Book book : books) {
        if (!book.isIssued()) {
            System.out.println(book);
            found = true;
        }
    }

    if (!found) {
        System.out.println("No available books.");
    }
}
    public void updateBook(int id, String newTitle, String newAuthor) {
    for (Book book : books) {
        if (book.getId() == id) {
            book.setTitle(newTitle);
            book.setAuthor(newAuthor);
            System.out.println("Book updated successfully.");
            return;
        }
    }

    System.out.println("Book not found.");
}
    public void countBooks() {
    System.out.println("Total number of books: " + books.size());

    int issued = 0;
    int available = 0;

    for (Book book : books) {
        if (book.isIssued()) {
            issued++;
        } else {
            available++;
        }
    }

    System.out.println("Issued books: " + issued);
    System.out.println("Available books: " + available);
}

public void searchBookById(int id) {
    for (Book book : books) {
        if (book.getId() == id) {
            System.out.println(book);
            return;
        }
    }
    System.out.println("Book not found.");
}
}

public class LibraryManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();
        
        User user = new User("admin", "1234");
        System.out.println("================================");
        System.out.println("   LIBRARY MANAGEMENT SYSTEM");
        System.out.println("================================");

        System.out.print("Enter User ID: ");
        String userId = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        if (!user.login(userId, password)) {
            System.out.println("\nInvalid User ID or Password!");
            sc.close();
            return;
        }

        System.out.println("\nLogin Successful!");


        while (true) {
            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. Display Books");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Delete Book");
            System.out.println("6. Display Available book");
            System.out.println("7. Update Book");
            System.out.println("7. Count Books");
            System.out.println("9. Search Book by ID");
            System.out.println("10. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine(); 

                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();

                    library.addBook(new Book(id, title, author));
                    break;

                case 2:
                    library.displayBooks();
                    break;

                case 3:
                    System.out.print("Enter Book ID to issue: ");
                    int issueId = sc.nextInt();
                    library.issueBook(issueId);
                    break;

                case 4:
                    System.out.print("Enter Book ID to return: ");
                    int returnId = sc.nextInt();
                    library.returnBook(returnId);
                    break;
                case 5:
                    System.out.print("Enter Book ID to delete: ");
                    int deleteId = sc.nextInt();
                    library.deleteBook(deleteId);
                    break;
                case 6:
                    library.displayAvailableBooks();
                    break;
               
                case 7:
                    System.out.print("Enter Book ID to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine(); 
                    System.out.print("Enter New Title: ");
                    String newTitle = sc.nextLine();

                    System.out.print("Enter New Author: ");
                    String newAuthor = sc.nextLine();
                    library.updateBook(updateId, newTitle, newAuthor);
                    break;
                case 8:
                    library.countBooks();
                    break;
                case 9:
                    System.out.print("Enter Book ID: ");
                    int searchId = sc.nextInt();
                    library.searchBookById(searchId);
                    break;
                case 10:
                    System.out.println("Thank you for using the system.");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}

