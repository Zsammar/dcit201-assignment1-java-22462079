// Full Name: Ahmed Sama || Student ID: 22462079 || QUESTION 1

public class WalletTest {

  public static void main(String[] args) {
    MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
    MoMoWallet kofi = new MoMoWallet("Kofi Yiadom", "0557654321", "4321");
  
    System.out.println("\n====== DEPOSITS ======");
    System.out.println("Deposit 8000: " + ama.deposit(8000));
    System.out.println("Deposit 0: " + ama.deposit(0));
    System.out.println("Deposit -50: " + ama.deposit(-50));


    System.out.println("\n====== WITHDRAWALS ======");
    System.out.println("Wrong PIN: " + ama.withdraw(100, "0000"));
    System.out.println("Withdraw 0: " + ama.withdraw(0, "1234"));
    System.out.println("Withdraw 1000: " + ama.withdraw(1000, "1234"));
  
  
    System.out.println("\n====== TRANSFERS ======");
    System.out.println("Transfer 2000 to Kofi: " + ama.transfer(kofi,2000, "1234"));
    System.out.println("Transfer with wrong PIN: " + ama.transfer(kofi, 10, "0000"));
    System.out.println("Transfer to null: " + ama.transfer(null, 10, "1234"));
    System.out.println("Transfer to same wallet: " + ama.transfer(ama, 10, "1234"));


    System.out.println("\n====== LIMITS ======");
    System.out.println("Kofi withdraws 3000 (balance 2000): " + kofi.withdraw(3000, "4321"));
    // Ama has used 3000 of her 5000 limit and has 2000 left
    System.out.println("Ama withdraws 2500 (over daily limit): " + ama.withdraw(2500, "1234"));
    System.out.println("Ama transfers 2500 (over daily limit): " + ama.transfer(kofi, 2500, "1234"));
    System.out.println("Ama withdraws 2000 (within daily limit): " + ama.withdraw(2000, "1234"));


    System.out.println("\n====== CHANGE PIN ======");
    System.out.println("Wrong old PIN: " + ama.changePin("0000", "5678"));
    System.out.println("New PIN too short: " + ama.changePin("1234", "56"));
    System.out.println("Correct change: " + ama.changePin("1234", "5678"));
    System.out.println("Old PIN after change: " + ama.withdraw(1, "1234"));
    System.out.println("New PIN accepted: " + ama.changePin("5678", "9999"));


    System.out.println("\n====== INVALID DETAILS ======");
    try {
      new MoMoWallet("Bad Phone", "12345", "1234");
    } catch (IllegalArgumentException e) {
      System.out.println("Caught: " + e.getMessage());
    }
    try {
      new MoMoWallet("Bad PIN", "0201112223", "1234");
    } catch (IllegalArgumentException e) {
      System.out.println("Caught: " + e.getMessage());
    }

    System.out.println("\n====== FINAL WALLETS ======");
    System.out.println(ama);
    System.out.println(kofi);
    System.out.println(ama.getOwnerName() + " transactions: " + ama.getTransactionCount());
    System.out.println(kofi.getOwnerName() + " transactions: " + kofi.getTransactionCount());
    System.out.println("getPhoneNumber(): " + ama.getPhoneNumber());
    System.out.println("getBalance(): " + ama.getBalance());
  }
}