public class BankSimulation {
    public static void main(String[] args) throws InterruptedException {
        BankAccount account = new BankAccount(1000);

        Thread client1 = new Thread(new Client(account, "Клиент 1"));
        Thread client2 = new Thread(new Client(account, "Клиент 2"));
        Thread client3 = new Thread(new Client(account, "Клиент 3"));

        client1.start();
        client2.start();
        client3.start();

        // Ждем завершения всех потоков
        client1.join();
        client2.join();
        client3.join();

        System.out.println("Финальный баланс: " + account.getBalance());
    }
}