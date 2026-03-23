public class Main {
    public static void main(String[] args) {
        Library library = new Library(10);
        Reader reader = new Reader("ШIvan", "Smith", "LIB-123");


        library.addBook(new Book("Java Fundamentals", "Herbert Schildt", 1000, true));
        library.addBook(new Book("Clean Code", "Robert Martin", 450, true));

        System.out.println("--- Available books ---");
        library.printAvailableBooks(); //

        System.out.println("\n--- Checking out a book ---");
        library.borrowBook("Clean Code", reader); //

        System.out.println("\n--- State after checkout ---");
        library.printAvailableBooks(); //
        reader.printData();

        System.out.println("\n--- Returning book ---");
        library.returnBook("Clean Code", reader); //
        reader.printData();
    }
}