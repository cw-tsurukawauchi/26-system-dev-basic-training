public class SmartPhone {
    String model;
    int battery;

    void useBattery(int percentage){
        this.battery -= percentage;
        if(this.battery < 0){
            this.battery = 0;
        }
        System.out.println("バッテリーを" + percentage + "%消費しました。");
        this.displayBattery();
    }

    void chargeBattery(int percentage){
        this.battery += percentage;
        if(this.battery > 100){
            this.battery = 100;
        }
        System.out.println(percentage + "%充電しました。");
        this.displayBattery();
    }

    void displayBattery(){
        System.out.println("現在のバッテリー残量: " + battery + "%");
    }
}
