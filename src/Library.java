public class Library {
    private Book[] books;
    private int bookCount;

    public Library(int capacity) {
        this.books = new Book[capacity];
        this.bookCount = 0;
    }

    public void addBook(Book book) {
        if (bookCount < books.length) {
            books[bookCount] = book;
            bookCount++;
        } else {
            System.out.println("The library is overcrowded!");
        }
    }

    public void printAvailableBooks() {
        for (int i = 0; i < bookCount; i++) {
            if (books[i].isAvailable()) {
                books[i].printInfo();
            }
        }
    }

    public Book findBookByTitle(String title) {
        for (int i = 0; i < bookCount; i++) {
            if (books[i].getTitle().equals(title)) {
                return books[i];
            }
        }
        return null;
    }


    public int countAvailableBooks() {
        int count = 0;
        for (int i = 0; i < bookCount; i++) {
            if (books[i].isAvailable()) {
                count++;
            }
        }
        return count;
    }
    // Добавь это внутрь класса Library:
    public void borrowBook(String title, Reader reader) {
        Book foundBook = findBookByTitle(title); // [cite: 85]
        if (foundBook != null && foundBook.isAvailable()) { // [cite: 85]
            foundBook.borrow();
            reader.increaseBorrowedCount();
            System.out.println("The book has been successfully issued.");
        } else {
            System.out.println("The book was not found or has already been issued.");
        }
    }

    public void returnBook(String title, Reader reader) {
        Book foundBook = findBookByTitle(title); // [cite: 85]
        if (foundBook != null && !foundBook.isAvailable()) {
            foundBook.returnBook();
            reader.decreaseBorrowedCount();
            System.out.println("The book has been successfully returned.");
        }
    }
}