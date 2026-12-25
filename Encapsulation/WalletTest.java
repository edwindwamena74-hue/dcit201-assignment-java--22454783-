public class WalletTest {

    public static void main(String[] args) {

        // Create two wallets
        MoMoWallet wallet1 = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Kojo Mensah", "0551234567", "5678");

        // 1. Valid deposit
        System.out.println("Valid deposit: " + wallet1.deposit(6000));

        // 2. Invalid deposit
        System.out.println("Invalid deposit: " + wallet1.deposit(-100));

        // 3. Wrong PIN withdrawal
        System.out.println("Wrong PIN withdrawal: " + wallet1.withdraw(500, "9999"));

        // 4. Successful withdrawal
        System.out.println("Successful withdrawal: " + wallet1.withdraw(1000, "1234"));

        // 5. Withdrawal exceeding balance
        System.out.println("Insufficient balance: " + wallet1.withdraw(10000, "1234"));

        // 6. Daily withdrawal limit
        System.out.println("Daily limit test: " + wallet1.withdraw(4500, "1234"));

        // 7. Successful transfer
        System.out.println("Transfer: " + wallet1.transfer(wallet2, 200, "1234"));

        // 8. Change PIN
        System.out.println("Change PIN: " + wallet1.changePin("1234", "4321"));

        // 9. Invalid phone number
        try {
            MoMoWallet wallet3 = new MoMoWallet("Kofi", "1234567890", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone test: " + e.getMessage());
        }

        // Display final wallet details
        System.out.println("\nFinal wallet details:");
        System.out.println(wallet1);
        System.out.println(wallet2);

        // Display transaction counts
        System.out.println("Ama's transactions: " + wallet1.getTransactionCount());
        System.out.println("Kojo's transactions: " + wallet2.getTransactionCount());
    }
}
