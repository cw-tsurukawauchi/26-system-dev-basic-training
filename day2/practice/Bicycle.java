public class Bicycle {
    String type;
    int speed;

    void calculateDistance(int hours){
        System.out.println(type + "で" + hours + "時間走ると、走行距離は" + speed * hours + "kmです。");
    }
}
