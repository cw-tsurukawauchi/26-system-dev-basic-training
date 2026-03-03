public class Exercise6 {
  public static void main(String[] args) {
    Smartphone6 phone = new Smartphone6();
    phone.maker = "Apple";
    phone.model = "iPhone";
    phone.battery = 30;
    phone.isPowerOn = true;

    phone.battery = phone.calcRemainingBattery(15);
    phone.showInfo();
  }
}
