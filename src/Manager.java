public class Manager extends RequestHandler {

    @Override
    public void handleRequest(Book book, User user) {
        System.out.println("Manager approved borrowing request for: " + book.getTitle());
        book.borrowBook(user);
    }
}