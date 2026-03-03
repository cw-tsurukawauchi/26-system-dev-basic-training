public class Exercise18 {
  public static void main(String[] args) {
    for(int i = 2; i <= 100; i++){
      // 素数かどうかのboolean変数を置く
      boolean isPrimeNumber =true;
      // i と同じ数を含めないために j < i にする
      for(int j = 2; j < i; j++){
        // i ÷ j が 0 なら割り切れるためfalse
       if(i % j == 0){
        isPrimeNumber = false;
        break;
       }
      }
      if(isPrimeNumber){
        System.out.println(i + " ");
      }
    }
  }
}
