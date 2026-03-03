public class Practice9 {
    public static void main(String[] args) {
        Book harryPotter = new Book("ハリー・ポッターと賢者の石", "J.K.ローリング", 350);
        Book norwegianWood = new Book("ノルウェイの森", "村上春樹", 300);

        // 配列に格納
        Book[] bookList = {harryPotter, norwegianWood};

        BookManager manager = new BookManager(bookList);

        manager.displayAllInfo();
      }
}
