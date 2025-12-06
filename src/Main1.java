import java.util.*;
import java.util.concurrent.*;

public class Main1 {

    public static void main(String[] args) throws InterruptedException {
        Bank bank = new Bank();
        Random rnd = new Random();

        int N = 200;
        List<Account> accounts = new ArrayList<>();
        for (int i = 0; i < N; i++) {
            accounts.add(new Account(i, rnd.nextInt(10000)));
        }

        int before = accounts.stream().mapToInt(Account::getBalance).sum();
        System.out.println("Before: " + before);

        ExecutorService pool = Executors.newFixedThreadPool(200);

        for (int i = 0; i < 5000; i++) {
            pool.submit(() -> {
                Account a = accounts.get(rnd.nextInt(N));
                Account b = accounts.get(rnd.nextInt(N));
                int amount = rnd.nextInt(100);

                if (a != b) {
                    bank.transfer(a, b, amount);
                }
            });
        }

        pool.shutdown();
        pool.awaitTermination(10, TimeUnit.SECONDS);

        int after = accounts.stream().mapToInt(Account::getBalance).sum();
        System.out.println("After: " + after);

        System.out.println("SUM IS " + (before == after ? "OK" : "BROKEN"));
    }
}
