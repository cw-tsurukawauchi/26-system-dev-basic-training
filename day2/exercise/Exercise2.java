public class Exercise2 {
  public static void main(String[] args) {
    Smartphone1 phone = new Smartphone1();
    phone.maker = "Apple";
    phone.model = "iPhone";
    phone.battery = 80;
    phone.isPowerOn = true;
        
    System.out.println("メーカー: " + phone.maker);
    System.out.println("機種名: " + phone.model);
    System.out.println("バッテリー: " + phone.battery + "%");

    if (phone.isPowerOn) {
      System.out.println("電源状態: ON");
    } else {
      System.out.println("電源状態: OFF");
    }
  }
}
