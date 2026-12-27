// Name: Louis Kwakye
// Student ID: 22462622
// Question 1: Encapsulation (Mobile Money Wallet) - test program

public class WalletTest {

    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "4321");

        System.out.println("--- Deposits ---");
        System.out.println("Deposit 8000 (valid): " + ama.deposit(8000));
        System.out.println("Deposit -50 (invalid): " + ama.deposit(-50));
        System.out.println("Deposit 0 (invalid): " + ama.deposit(0));

        System.out.println("--- Withdrawals ---");
        System.out.println("Withdraw 500 with wrong PIN: " + ama.withdraw(500, "0000"));
        System.out.println("Withdraw 0 (invalid): " + ama.withdraw(0, "1234"));
        System.out.println("Withdraw 1000 with correct PIN: " + ama.withdraw(1000, "1234"));
        System.out.println("Balance now: " + ama.getBalance());

        System.out.println("--- Transfers ---");
        System.out.println("Transfer 1500 to Kofi: " + ama.transfer(kofi, 1500, "1234"));
        System.out.println("Transfer to same wallet: " + ama.transfer(ama, 100, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 100, "1234"));
        System.out.println("Ama balance: " + ama.getBalance());
        System.out.println("Kofi balance: " + kofi.getBalance());

        System.out.println("--- Limits ---");
        System.out.println("Kofi withdraws 9000 (more than balance): " + kofi.withdraw(9000, "4321"));
        // Ama has 5500 left and has already used 2500 of her 5000 limit
        System.out.println("Ama withdraws 3000 (breaks daily limit): " + ama.withdraw(3000, "1234"));
        System.out.println("Ama withdraws 2500 (exactly at the limit): " + ama.withdraw(2500, "1234"));

        System.out.println("--- PIN change ---");
        System.out.println("Change PIN with wrong old PIN: " + kofi.changePin("1111", "5678"));
        System.out.println("Change PIN to 12 (not 4 digits): " + kofi.changePin("4321", "12"));
        System.out.println("Change PIN to 5678: " + kofi.changePin("4321", "5678"));
        System.out.println("Withdraw 200 with old PIN: " + kofi.withdraw(200, "4321"));
        System.out.println("Withdraw 200 with new PIN: " + kofi.withdraw(200, "5678"));

        System.out.println("--- Invalid wallets ---");
        try {
            MoMoWallet bad = new MoMoWallet("Yaw", "12345", "1234");
            System.out.println(bad);
        } catch (IllegalArgumentException e) {
            System.out.println("Error caught: " + e.getMessage());
        }
        try {
            MoMoWallet bad = new MoMoWallet("Yaw", "0241112223", "12a4");
            System.out.println(bad);
        } catch (IllegalArgumentException e) {
            System.out.println("Error caught: " + e.getMessage());
        }

        System.out.println("--- Final wallets ---");
        System.out.println(ama);
        System.out.println("Transactions: " + ama.getTransactionCount());
        System.out.println(kofi);
        System.out.println("Transactions: " + kofi.getTransactionCount());
    }
}
