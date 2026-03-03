import java.util.Scanner;

public class Exercise13 {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    System.out.print("西暦年を入力してください（例：2024）：");
    int year = scanner.nextInt();
    if(year % 400 == 0){
      System.out.println(year + "年はうるう年です");
    }else if(year % 100 == 0){
      System.out.println(year + "年は平年です");
    }else if(year % 4 == 0){
      System.out.println(year + "年はうるう年です");
    }else{
      System.out.println(year + "年は平年です");
    }
    
    scanner.close();
  }
}
