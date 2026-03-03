public class Exercise9 {
  public static void main(String[] args) {
    int total =0;
    for(int i = 1; i <= 100; i++){
      if(i % 2 == 0){
        continue;
      }
      total = total + i;
    }
    System.out.println("最終結果: " + total);
  }
}
