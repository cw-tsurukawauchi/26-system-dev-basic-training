public class Practice4 {
  public static void main(String[] args) {
    BankAccount bankAccount = new BankAccount();

    bankAccount.owner = "鶴川内";
    bankAccount.balance = 0;

    bankAccount.deposit(5000);
    bankAccount.withdraw(2000);
    bankAccount.withdraw(10000);
  }
}
