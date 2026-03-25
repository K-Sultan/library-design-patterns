public class PremiumEBook extends BookDecorator {

    public PremiumEBook(Book decoratedBook) {
        super(decoratedBook);
    }

    @Override
    public void borrowBook(User user) {
        if (user.isPremium()) {
            decoratedBook.borrowBook(user);
            System.out.println("Premium access granted for e-book: " + getTitle());
        } else {
            System.out.println("Access denied. Premium membership required for e-book: " + getTitle());
        }
    }
}