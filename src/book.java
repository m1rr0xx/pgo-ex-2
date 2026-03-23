public class Book {
    private String title;
    private String author;
    private int pageCount;
    private boolean available;

    public Book(String title, String author, int pageCount, boolean available) {
        this.title = title;
        this.author = author;
        this.pageCount = pageCount;
        this.available = available;
    }

    public void borrow() {
        if (available) {
            available = false;
        } else {
            System.out.println("Book is visible");
        }
    }

    public void returnBook() {
        available = true;
    }

    public void printInfo() {
        System.out.println("Book: " + title + " (" + author + "), Page: " + pageCount + ", Avaliable: " + available);
    }

    public String getTitle() {
        return title;
    }

    public boolean isAvailable() {
        return available;
    }
}