public class Weather {
    int temperature;

    void setTemperature(int temp){
        temperature = temp;
        System.out.println("現在の気温は" + temperature + "度です。");
        displayWeather();
    }

    void displayWeather(){
        if(temperature >= 30){
            System.out.println("暑いですね！");
        } else if(temperature >= 20){
            System.out.println("ちょうどいい気温です。");
        } else if(temperature >= 10){
            System.out.println("少し肌寒いですね。");
        } else {
            System.out.println("寒いので暖かくして過ごしましょう。");
        }
    }
}
