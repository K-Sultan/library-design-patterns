public class PremiumBook extends BookDecorator {

    public PremiumBook(Book decoratedBook) {
        super(decoratedBook);
    }

    @Override
    public void borrowBook(User user) {
        decoratedBook.borrowBook(user);
        System.out.println("Premium benefit: extra 10 days added for " + getTitle());
    }
}