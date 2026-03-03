public class Exercise12 {
  public static void main(String[] args) {
    int i = 1;
    int j = 1;
    int total = i + j;

    System.out.print(i);   // 最初の1を出力
    System.out.print("," + j); // 2つ目の1を出力

    while (total <= 100) {
      System.out.print("," + total);

      i = j;
      j = total;
      total = i + j;
    }
  }
}
