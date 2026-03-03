public class Appliance {
    String name;
    String brand;
    int power;

    void displayInfo(){
        System.out.println("家電名:" + name);
        System.out.println("メーカー:" + brand);
        System.out.println("消費電力:" + power + "W");
        System.out.println("");
    }
}
