class Smartphone5 {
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

    // 引数ありメソッドを追加、実務ではクラスに対して必要なメソッドをどんどん追加していく
    void chargeBattery(int amount) {
        battery += amount;

        if (battery > 100) {
            battery = 100;
        }

        System.out.println("充電しました。現在のバッテリー: " + battery + "%");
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