import java.util.Scanner;

public class Exercise7 {
  public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);

      System.out.print("正の正数を入力してください: ");
      int number = scanner.nextInt();
      int result = 1;

      for(int i = 1; i <= number; i++){
       result = result * i;
       
       // number = 5
       //1 1 * 1 = result
       //2 1 * 2 = result
       //3 2 * 3 = result
       //4 6 * 4 = result
       //5 24 * 5 = result
      
      }
      
      System.out.println(result);

      scanner.close();
  }
}
