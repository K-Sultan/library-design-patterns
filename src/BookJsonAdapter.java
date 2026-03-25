public class BookJsonAdapter extends Book {
    private ExternalBookData externalBookData;

    public BookJsonAdapter(ExternalBookData externalBookData) {
        super(externalBookData.getBookTitle());
        this.externalBookData = externalBookData;
    }

    @Override
    public boolean isAvailable() {
        return externalBookData.isBorrowable();
    }
}