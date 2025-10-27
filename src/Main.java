public class Main {
    public static void main(String[] args) {
            Book book1 = new Book ("Harry Potter", "J.K Rowling", 20, 2);
            Library library1 = new Library(book1, "Perpustakaan Kota");


            library1.showlibraryinfo();

            book1.adjustStock(5);

            library1.showlibraryinfo();

    }
}
