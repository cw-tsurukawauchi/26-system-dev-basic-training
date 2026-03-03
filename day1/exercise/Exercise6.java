import java.util.Scanner;

public class Exercise6 {
  public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);

      System.out.print("点数（1～100の整数）を入力してください: ");
      int score = scanner.nextInt();

      if(score >= 1 && score <= 100){
        if(score >= 90){
          System.out.println("優秀");
        }
        else if(score >= 70){
          System.out.println("良い");
        }
        else if(score >= 50){
          System.out.println("普通");
        }
        else if(score < 50){
          System.out.println("改善が必要");
        }
      }
      else{
        System.out.println("無効な入力");
      }
      //外側のifは必須ではない

      scanner.close();
  }
}
