public class Practice7 {
  public static void main(String[] args) {
    Bicycle bicycle = new Bicycle();
    bicycle.type = "ロードバイク";
    bicycle.speed = 30;

    RideManager rideManager = new RideManager(bicycle);

    rideManager.calculateMultipleDistances(3);
  }
}
