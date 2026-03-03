public class Exercise8 {
  public static void main(String[] args) {
    int number;

    for(int l = 1; l <= 9 ; l++){
      for(int r =1; r <= 9 ; r++){
        number = l * r;
        System.out.println(l + "×" + r + "=" + (number));
        // ''だと、数値の足し算として計算されるので注意!
      }
    }
  }
}
