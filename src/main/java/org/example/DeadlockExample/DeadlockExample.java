package org.example.DeadlockExample;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class DeadlockExample {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        ExecutorService executor = Executors.newFixedThreadPool(1);
        CompletableFuture<String>[] holder = new CompletableFuture[1];

        // future2 запускается ЛЕНИВО (после использования)
        CompletableFuture<String> future1 = CompletableFuture.supplyAsync(() -> {
            System.out.println("future1 started");

            // future2 создаём тут (имитируем порядок)
            holder[0] = CompletableFuture.supplyAsync(() -> {
                System.out.println("future2 started");
                return "hello from future2";
            }, executor);

            try {
                return holder[0].get(); // ← ДЕДЛОК
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }, executor);

        System.out.println("result = " + future1.get()); // никогда не завершится
        executor.shutdown();
    }
}
