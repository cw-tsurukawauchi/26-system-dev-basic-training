public class Book {
    String title;
    String author;
    int pages;

    // コンストラクタ
    Book(String title, String author, int pages) {
        this.title = title;
        this.author = author;
        this.pages = pages;
    }

    void displayInfo() {
        System.out.println("タイトル: " + title);
        System.out.println("著者: " + author);
        System.out.println("ページ数: " + pages + "ページ");
        System.out.println("");
    }
}
