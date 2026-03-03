public class BookManager {
    Book[] books;

    // コンストラクタ
    BookManager(Book[] books) {
        this.books = books;
    }

    void displayAllInfo() {
        for (int i = 0; i < books.length; i++) {
            books[i].displayInfo();
        }
    }
}
