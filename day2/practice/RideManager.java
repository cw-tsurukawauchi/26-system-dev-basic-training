public class RideManager {
    Bicycle bicycle;

    RideManager(Bicycle bicycle){
        this.bicycle = bicycle;
    }

    void calculateMultipleDistances(int hours){
        for(int i = 1; i <= hours; i++){
            bicycle.calculateDistance(i);
        }
    }
}
