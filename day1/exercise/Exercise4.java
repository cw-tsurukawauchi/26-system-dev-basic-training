public class Exercise4 {
  public static void main(String[] args) {
    double principal = 1000000;
    double rate = 0.001;
    double years = 7;
    System.out.println("最終金額：" + principal * Math.pow( 1 + rate , years ) +"円");
    
    //小数点以下切り捨ての場合
    double finalAmount = principal * Math.pow( 1 + rate , years );
    int finalAmountInt = (int)finalAmount;
    System.out.println("最終金額：" + finalAmountInt + "円");
  }
}
