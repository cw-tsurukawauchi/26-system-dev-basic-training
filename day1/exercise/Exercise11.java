import java.util.Scanner;

public class Exercise11 {
  public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);

      System.out.print("正の整数を入力してください: ");
      int number = scanner.nextInt();

      // print → 同じ行に数字を並べる
      // 例：1 1 1 1
      // println → 行の終わりで改行
      // 例：1
      // 　　1
      // 　　1
      // 　　1

      //階段の行数
      for(int i =1; i <= number; i++){
        //1からその行番号まで数字を出力
        for(int j =1; j <=i; j++){
          System.out.print(j + "");
        }
        //改行
        System.out.println();
      }

      scanner.close();
  }
}
