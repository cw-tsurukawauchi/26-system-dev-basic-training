public class BankAccount{
    String owner;
    int balance;

    void deposit(int amount){
        balance += amount;
        System.out.println(amount + "円を入金しました。");
        displayBalance();
    }

    void withdraw(int amount){
        if(balance < amount){
            System.out.println(amount + "円を出金しようとしましたが、残高が足りません。");
            return;
        }
        balance -= amount;
        System.out.println(amount + "円を出金しました。");
        displayBalance();
    }

    void displayBalance(){
        System.out.println("現在の口座残高: " + balance);
    }
}