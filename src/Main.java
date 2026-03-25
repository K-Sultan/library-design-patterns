public class Main {
    public static void main(String[] args) {

        // 1) Singleton + Facade
        LibraryService library = LibraryService.getInstance();

        // Users
        User normalUser = new User("John", false);
        User premiumUser = new User("Alex", true);

        // 2) Factory
        Book book1 = BookFactory.createBook("normal", "Harry Potter");
        Book book2 = BookFactory.createBook("physical", "Clean Code");
        Book book3 = BookFactory.createBook("historical", "Ancient Egypt");
        Book book4 = BookFactory.createBook("ebook", "Java Design Patterns");

        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);
        library.addBook(book4);

        System.out.println("===== Observer Test =====");
        book1.addObserver(normalUser);
        book1.addObserver(premiumUser);
        library.borrowBook("Harry Potter", normalUser);
        library.returnBook("Harry Potter");

        System.out.println("\n===== Decorator Test: PremiumBook =====");
        Book premiumBook = new PremiumBook(book2);
        premiumBook.borrowBook(premiumUser);

        System.out.println("\n===== Decorator Test: PremiumEBook =====");
        Book premiumEBook = new PremiumEBook(book4);
        premiumEBook.borrowBook(normalUser);
        premiumEBook.borrowBook(premiumUser);

        System.out.println("\n===== Chain of Responsibility Test =====");
        RequestHandler librarian = new Librarian();
        RequestHandler manager = new Manager();
        librarian.setNextHandler(manager);

        librarian.handleRequest(book2, normalUser);
        librarian.handleRequest(book3, normalUser);

        System.out.println("\n===== Adapter Test =====");
        ExternalBookData jsonBook = new ExternalBookData(
                "Design Patterns",
                true,
                "Erich Gamma",
                1994
        );

        Book adaptedBook = new BookJsonAdapter(jsonBook);
        library.addBook(adaptedBook);
        library.borrowBook("Design Patterns", premiumUser);
    }
}