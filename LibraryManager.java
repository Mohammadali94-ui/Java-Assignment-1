import java.util.ArrayList;
import java.util.Scanner;

public class LibraryManager {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        ArrayList<Book> books = new ArrayList<Book>();
        int choice;

        do {
            // Displays the main menu options for the user
            showMenu();
            choice = getInt(input, 1, 7);

            switch (choice) {
                case 1:
                    addBook(input, books);
                    break;
                case 2:
                    displayAllBooks(books);
                    break;
                case 3:
                    displayAvailableBooks(books);
                    break;
                case 4:
                    searchByAuthor(input, books);
                    break;
                case 5:
                    checkoutBook(input, books);
                    break;
                case 6:
                    returnBook(input, books);
                    break;
                case 7:
                    System.out.println("Goodbye!");
                    break;
            }

            System.out.println();

        } while (choice != 7);

        input.close();
    }

    // Menu
    public static void showMenu() {
        System.out.println("===== Library Book Management System =====");
        System.out.println("1. Add a new book");
        System.out.println("2. Display all books");
        System.out.println("3. Display all available books");
        System.out.println("4. Search books by author");
        System.out.println("5. Check out a book");
        System.out.println("6. Return a book");
        System.out.println("7. Exit");
        System.out.print("Enter choice: ");
    }

    // Add book
    public static void addBook(Scanner input, ArrayList<Book> books) {
        System.out.println("\n--- Add New Book ---");

        String title = getNonEmptyString(input, "Enter title: ");
        String author = getNonEmptyString(input, "Enter author: ");
        String isbn = getValidIsbn(input);

        books.add(new Book(title, author, isbn, true));
        System.out.println("Book added successfully!");
    }

    // Display all books
    public static void displayAllBooks(ArrayList<Book> books) {
        System.out.println("\n--- All Books ---");

        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        sortByTitle(books);

        int availableCount = 0;
        for (Book b : books) {
            if (b.isAvailable()) {
                availableCount++;
            }
        }

        System.out.println("Total books: " + books.size());
        System.out.println("Available: " + availableCount +
                " | Checked Out: " + (books.size() - availableCount));
        System.out.println();

        for (int i = 0; i < books.size(); i++) {
            System.out.println("Book #" + (i + 1));
            books.get(i).displayInfo();
            System.out.println("---------------------------");
        }
    }

    // Display available books
    public static void displayAvailableBooks(ArrayList<Book> books) {
        System.out.println("\n--- Available Books ---");

        boolean found = false;
        for (Book b : books) {
            if (b.isAvailable()) {
                b.displayInfo();
                System.out.println("---------------------------");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No available books.");
        }
    }

    // Search by author
    // Allows searching books by author name
    public static void searchByAuthor(Scanner input, ArrayList<Book> books) {
        System.out.println("\n--- Search by Author ---");

        String search = getNonEmptyString(input, "Enter author name: ").toLowerCase();
        boolean found = false;

        for (Book b : books) {
            if (b.getAuthor().toLowerCase().contains(search)) {
                b.displayInfo();
                System.out.println("---------------------------");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books found for that author.");
        }
    }

    // Checkout book
    public static void checkoutBook(Scanner input, ArrayList<Book> books) {
        System.out.println("\n--- Check Out Book ---");

        String isbn = getValidIsbn(input);

        for (Book b : books) {
            if (b.getIsbn().equals(isbn)) {
                if (!b.isAvailable()) {
                    System.out.println("Book already checked out.");
                } else {
                    b.setAvailable(false);
                    System.out.println("Book checked out successfully!");
                }
                return;
            }
        }

        System.out.println("Book not found.");
    }

    // Return book
    public static void returnBook(Scanner input, ArrayList<Book> books) {
        System.out.println("\n--- Return Book ---");

        String isbn = getValidIsbn(input);

        for (Book b : books) {
            if (b.getIsbn().equals(isbn)) {
                if (b.isAvailable()) {
                    System.out.println("Book is already available.");
                } else {
                    b.setAvailable(true);
                    System.out.println("Book returned successfully!");
                }
                return;
            }
        }

        System.out.println("Book not found.");
    }

    // Input helpers
    public static int getInt(Scanner input, int min, int max) {
        int num;
        while (true) {
            if (input.hasNextInt()) {
                num = input.nextInt();
                input.nextLine();
                if (num >= min && num <= max) {
                    return num;
                }
            } else {
                input.nextLine();
            }
            System.out.print("Invalid input. Enter " + min + "-" + max + ": ");
        }
    }

    public static String getNonEmptyString(Scanner input, String prompt) {
        String text;
        while (true) {
            System.out.print(prompt);
            text = input.nextLine();
            if (!text.trim().isEmpty()) {
                return text.trim();
            }
            System.out.println("Input cannot be empty.");
        }
    }

    public static String getValidIsbn(Scanner input) {
        String isbn;
        while (true) {
            System.out.print("Enter ISBN (10 or 13 digits): ");
            isbn = input.nextLine().trim();
            if ((isbn.length() == 10 || isbn.length() == 13) && isbn.matches("\\d+")) {
                return isbn;
            }
            System.out.println("Invalid ISBN.");
        }
    }

    // Simple sort by title
    // Sorts books alphabetically by title
    public static void sortByTitle(ArrayList<Book> books) {
        for (int i = 0; i < books.size() - 1; i++) {
            for (int j = 0; j < books.size() - 1 - i; j++) {
                if (books.get(j).getTitle()
                        .compareToIgnoreCase(books.get(j + 1).getTitle()) > 0) {

                    Book temp = books.get(j);
                    books.set(j, books.get(j + 1));
                    books.set(j + 1, temp);
                }
            }
        }
    }
}