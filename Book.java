// Book class represents a library book with encapsulated fields
public class Book {

    // Private fields (Encapsulation)
    private String title;
    private String author;
    private String isbn;
    private boolean available;

    // Default constructor
    public Book() {
        title = "Unknown";
        author = "Unknown";
        isbn = "0000000000";
        available = true;
    }

    // Parameterized constructor
    public Book(String title, String author, String isbn, boolean available) {
        setTitle(title);
        setAuthor(author);
        setIsbn(isbn);
        this.available = available;
    }

    // Getters
    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public boolean isAvailable() {
        return available;
    }

    // Setters with validation
    public boolean setTitle(String title) {
        if (title != null && !title.trim().isEmpty()) {
            this.title = title.trim();
            return true;
        }
        return false;
    }

    public boolean setAuthor(String author) {
        if (author != null && !author.trim().isEmpty()) {
            this.author = author.trim();
            return true;
        }
        return false;
    }

    // ISBN must be 10 or 13 digits
    public boolean setIsbn(String isbn) {
        if (isbn == null) return false;

        String clean = isbn.trim();
        if ((clean.length() == 10 || clean.length() == 13) && digitsOnly(clean)) {
            this.isbn = clean;
            return true;
        }
        return false;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    // Helper method
    private boolean digitsOnly(String text) {
        for (int i = 0; i < text.length(); i++) {
            if (!Character.isDigit(text.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    // Display book details
    public void displayInfo() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("ISBN: " + isbn);
        System.out.println("Status: " + (available ? "Available" : "Checked Out"));
    }
}