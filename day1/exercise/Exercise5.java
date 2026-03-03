import java.util.Scanner;

public class Exercise5 {
  public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);

      System.out.print("月（1～12の整数）を入力してください: ");
      int month = scanner.nextInt();

      if(month >= 3 && month <= 5){
        System.out.println("春");
      }
      else if(month >=6 && month <=8){
        System.out.println("夏");
      }
      else if(month >=9 && month <=11){
        System.out.println("秋");
      }
      else if(month == 12 || month >= 1 && month <= 2){
        System.out.println("冬");
      }
      else{
        System.out.println("無効な入力");
      }

      scanner.close();
  }
}
