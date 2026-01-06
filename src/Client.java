import java.util.Random;

public class Client implements Runnable {
    private BankAccount account;
    private String name;
    private Random random = new Random();

    public Client(BankAccount account, String name) {
        this.account = account;
        this.name = name;
    }

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println(name + " пытается выполнить операцию...");

            boolean isDeposit = random.nextBoolean();
            int amount = 50 + random.nextInt(201);

            if (isDeposit) {
                account.deposit(amount);
            } else {
                account.withdraw(amount);
            }

            try {
                Thread.sleep(random.nextInt(500));
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
