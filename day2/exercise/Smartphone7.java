class Smartphone7 {
    String maker;
    String model;
    int battery;
    boolean isPowerOn;

    // コンストラクタを追加
    Smartphone7(String maker, String model, int battery, boolean isPowerOn) {
        this.maker = maker;
        this.model = model;
        this.battery = battery;
        this.isPowerOn = isPowerOn;
    }

    void pressPowerButton() {
        if (isPowerOn) {
            isPowerOn = false;
            System.out.println("電源をOFFにしました。");
        } else {
            isPowerOn = true;
            System.out.println("電源をONにしました。");
        }
    }

    void chargeBattery(int amount) {
        battery += amount;

        if (battery > 100) {
            battery = 100;
        }

        System.out.println("充電しました。現在のバッテリー: " + battery + "%");
    }

    int calcRemainingBattery(int use) {
        int remaining = battery - use;
        System.out.println("バッテリーを" + use + "%消費しました。");
        if (remaining < 0) {
            remaining = 0;
        }
        return remaining;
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
