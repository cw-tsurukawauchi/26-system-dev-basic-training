public class Exercise15 {
  public static void main(String[] args) {
    int[] numbers = {12, 45, 2, 89, 33, 7, 61};
    int max =numbers[0];
    for(int i = 1; i < numbers.length; i++){
      if(numbers[i] > max){
        max = numbers[i];
      }
    }
    System.out.println("この配列の最大値は " + max + " です");
  }
}
