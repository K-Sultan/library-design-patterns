public class Librarian extends RequestHandler {

    @Override
    public void handleRequest(Book book, User user) {
        if (book instanceof HistoricalBook) {
            System.out.println("Librarian cannot approve historical books. Forwarding to Manager...");
            if (nextHandler != null) {
                nextHandler.handleRequest(book, user);
            }
        } else {
            System.out.println("Librarian approved borrowing request for: " + book.getTitle());
            book.borrowBook(user);
        }
    }
}