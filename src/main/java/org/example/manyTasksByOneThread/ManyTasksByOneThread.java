package org.example.manyTasksByOneThread;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ManyTasksByOneThread {
    public static void main(String[] args) throws InterruptedException {
        // пул из одного потока
        ExecutorService executor = Executors.newSingleThreadExecutor();

        // первая задача
        CompletableFuture<Void> task1 = CompletableFuture.runAsync(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("Task1 step " + i);
                try { Thread.sleep(50); } catch (InterruptedException e) {}
            }
        }, executor);

        // вторая задача — будет выполняться после первой, но через async + тот же executor
        CompletableFuture<Void> task2 = task1.thenRunAsync(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("Task2 step " + i);
                try { Thread.sleep(50); } catch (InterruptedException e) {}
            }
        }, executor);

        // третья задача — сразу, без зависимости
        CompletableFuture<Void> task3 = CompletableFuture.runAsync(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("Task3 step " + i);
                try { Thread.sleep(50); } catch (InterruptedException e) {}
            }
        }, executor);

        // ждём завершения всех задач
        CompletableFuture.allOf(task1, task2, task3).join();

        executor.shutdown();
    }
}
