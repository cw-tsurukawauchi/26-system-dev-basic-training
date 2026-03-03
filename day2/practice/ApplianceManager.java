public class ApplianceManager {
    Appliance[] appliances;

    void displayAllInfo(){
        for (int i = 0; i < appliances.length; i++) {
            appliances[i].displayInfo();
        }
    }
}
