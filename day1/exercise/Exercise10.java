public class Exercise10 {
  public static void main(String[] args) {
    //偶数
    int evenNumber =0;
    for(int i = 1; i <= 100; i++){
      if(i % 2 != 0){
        continue;
      }

      evenNumber = evenNumber + i;
    }
    System.out.println("偶数の合計: " + evenNumber);

    //奇数
    int oddNumber =0;
    for(int i = 1; i <= 100; i++){
      if(i % 2 == 0){
        continue;
      }

      oddNumber = oddNumber + i;
    }
    System.out.println("奇数の合計: " + oddNumber);
  }
}
