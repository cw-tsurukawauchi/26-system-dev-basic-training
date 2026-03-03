import java.util.Scanner;

public class Exercise17 {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.print("金額を入力してください：");
    int amount = scanner.nextInt();

    int[] coins = {500, 100, 50, 10, 5, 1};

    for (int i = 0; i < coins.length; i++) {
      int count = amount / coins[i];   // 枚数
      amount = amount % coins[i];       // 残り金額
      System.out.println(coins[i] + "円: " + count + "枚");
    }

    scanner.close();
  }
}
