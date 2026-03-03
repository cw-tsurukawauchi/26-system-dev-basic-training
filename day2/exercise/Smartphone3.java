class Smartphone3 {
    String maker;
    String model;
    int battery;
    boolean isPowerOn;

    void pressPowerButton() {
        if (isPowerOn) {
            isPowerOn = false;
            System.out.println("電源をOFFにしました。");
        } else {
            isPowerOn = true;
            System.out.println("電源をONにしました。");
        }
    }

    void showInfo() {
        System.out.println("メーカー: " + maker);
        System.out.println("機種名: " + model);
        System.out.println("バッテリー: " + battery + "%");

        if (isPowerOn) {
            System.out.println("電源状態: ON");
        } else {
            System.out.println("電源状態: OFF");
        }
    }
}