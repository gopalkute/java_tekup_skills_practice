package methodexamples.examples;

public class BookStoreExample {

    //case 1
    void openStore() {
        System.out.println("Bookstore is open");
    }

    //case 2
    void showBookTitle(String title) {
        System.out.println("Book: " + title);
    }

    //case 3
    int getTotalShelves() {
        return 12;
    }

    //case 4
    int remainingPages(int totalPages, int readPages) {
        return totalPages - readPages;
    }
}
