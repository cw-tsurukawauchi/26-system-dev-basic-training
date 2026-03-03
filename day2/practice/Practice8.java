public class Practice8 {
  public static void main(String[] args) {
    Appliance refrigerator = new Appliance();
    refrigerator.name = "冷蔵庫";
    refrigerator.brand = "Panasonic";
    refrigerator.power = 150;

    Appliance washingMachine = new Appliance();
    washingMachine.name = "洗濯機";
    washingMachine.brand = "LG";
    washingMachine.power = 500;

    // 配列に格納
    Appliance[] applianceList = {refrigerator, washingMachine};

    ApplianceManager applianceManager = new ApplianceManager();
    applianceManager.appliances = applianceList;

    applianceManager.displayAllInfo();
  }
}
