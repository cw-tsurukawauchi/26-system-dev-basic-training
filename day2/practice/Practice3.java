public class Practice3 {
  public static void main(String[] args) {
    SmartPhone phone = new SmartPhone();

    phone.model = "iPhone";
    phone.battery = 100;

    phone.useBattery(30);
    phone.chargeBattery(20);
  }
}
