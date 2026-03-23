public class Main {
    public static void main(String[] args) {
        Book book1 = new Book("Basics of Economics", "Daniel Frost", 300, true);
        Book book2 = new Book("Programming", "Donald Knut", 800, true);
        Book book3 = new Book("Elon Musk Biography", "Walter Issacson", 150, false);

        book1.printInfo();
        book1.borrow();
        book1.printInfo();

        Reader reader1 = new Reader("Alan", "Ivan", "Vlad");
        reader1.increaseBorrowedCount();
        reader1.printData();

    }
}
