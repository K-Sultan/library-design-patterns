import java.util.ArrayList;
import java.util.List;

public class Book implements BookInterface {
    private String title;
    private boolean isAvailable;
    private List<BookObserver> observers = new ArrayList<>();

    public Book(String title) {
        this.title = title;
        this.isAvailable = true;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public String getTitle() {
        return title;
    }

    public void addObserver(BookObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(BookObserver observer) {
        observers.remove(observer);
    }

    public void notifyObservers() {
        for (BookObserver observer : observers) {
            observer.update("Book \"" + title + "\" is now available.");
        }
    }

    @Override
    public void borrowBook(User user) {
        if (isAvailable) {
            isAvailable = false;
            System.out.println(user.getName() + " " + title + " has been borrowed.");
        } else {
            System.out.println(title + " is not available.");
        }
    }

    @Override
    public void returnBook() {
        isAvailable = true;
        System.out.println(title + " has been returned.");
        notifyObservers();
    }
}