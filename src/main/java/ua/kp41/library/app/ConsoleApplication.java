package ua.kp41.library.app;

import ua.kp41.library.domain.Book;
import ua.kp41.library.domain.Library;
import ua.kp41.library.domain.Reader;
import ua.kp41.library.storage.BookCsvStorage;
import ua.kp41.library.storage.PathFileGateway;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.Scanner;

public class ConsoleApplication {
    private final Library library = new Library("Central Library");
    private final BookCsvStorage storage = new BookCsvStorage(new PathFileGateway());
    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        ConsoleApplication app = new ConsoleApplication();
        app.seedData();
        app.run();
    }

    private void seedData() {
        library.addBook(new Book("B1", "Java Basics", "Herbert Schildt", 2021, 3));
        library.addBook(new Book("B2", "Clean Code", "Robert Martin", 2008, 2));
        library.addReader(new Reader("R1", "Petro Ivanenko", "petro@example.com"));
    }

    private void run() {
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine();
            try {
                switch (choice) {
                    case "1" -> showBooks();
                    case "2" -> addBook();
                    case "3" -> addReader();
                    case "4" -> borrowBook();
                    case "5" -> returnBook();
                    case "6" -> exportBooks();
                    case "0" -> running = false;
                    default -> System.out.println("Unknown command");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        System.out.println("Program finished.");
    }

    private void printMenu() {
        System.out.println("\n=== Library menu ===");
        System.out.println("1. Show available books");
        System.out.println("2. Add book");
        System.out.println("3. Add reader");
        System.out.println("4. Borrow book");
        System.out.println("5. Return book");
        System.out.println("6. Export books to CSV");
        System.out.println("0. Exit");
        System.out.print("Choose option: ");
    }

    private void showBooks() {
        library.getAvailableBooksSortedByTitle().forEach(System.out::println);
        System.out.printf("Availability: %.2f%%%n", library.calculateAvailabilityPercent());
    }

    private void addBook() {
        System.out.print("Id: ");
        String id = scanner.nextLine();
        System.out.print("Title: ");
        String title = scanner.nextLine();
        System.out.print("Author: ");
        String author = scanner.nextLine();
        System.out.print("Year: ");
        int year = Integer.parseInt(scanner.nextLine());
        System.out.print("Copies: ");
        int copies = Integer.parseInt(scanner.nextLine());
        library.addBook(new Book(id, title, author, year, copies));
        System.out.println("Book added.");
    }

    private void addReader() {
        System.out.print("Id: ");
        String id = scanner.nextLine();
        System.out.print("Full name: ");
        String fullName = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        library.addReader(new Reader(id, fullName, email));
        System.out.println("Reader added.");
    }

    private void borrowBook() {
        System.out.print("Book id: ");
        String bookId = scanner.nextLine();
        System.out.print("Reader id: ");
        String readerId = scanner.nextLine();
        library.borrowBook(bookId, readerId);
        System.out.println("Book borrowed.");
    }

    private void returnBook() {
        System.out.print("Book id: ");
        String bookId = scanner.nextLine();
        System.out.print("Reader id: ");
        String readerId = scanner.nextLine();
        library.returnBook(bookId, readerId);
        System.out.println("Book returned.");
    }

    private void exportBooks() throws IOException {
        Path path = Path.of("books.csv");
        storage.exportBooks(path, library.getBooks(), Comparator.comparing(Book::getTitle));
        System.out.println("Books exported to " + path.toAbsolutePath());
    }
}
