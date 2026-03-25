public class BookFactory {

    public static Book createBook(String type, String title) {
        if (type.equalsIgnoreCase("ebook")) {
            return new EBook(title);
        } else if (type.equalsIgnoreCase("physical")) {
            return new PhysicalBook(title);
        } else if (type.equalsIgnoreCase("historical")) {
            return new HistoricalBook(title);
        } else {
            return new Book(title);
        }
    }
}