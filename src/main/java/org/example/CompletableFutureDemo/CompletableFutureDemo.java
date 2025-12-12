package org.example.CompletableFutureDemo;

import java.util.concurrent.*;

public class CompletableFutureDemo {

    public static void main(String[] args) {

        // Создаём пул из 2 потоков
        ExecutorService executor = Executors.newFixedThreadPool(2);

        try {

            // Асинхронная задача, которая работает 2 секунды
            CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
                System.out.println("Работаю в потоке: " + Thread.currentThread().getName());
                try {
                    Thread.sleep(2000);     // имитируем долгую работу
                } catch (InterruptedException e) {
                    throw new IllegalStateException("Задача была прервана");
                }
                return "Hello from async task!";
            }, executor);

            // Добавляем timeout — если задача дольше 1 секунды → ошибка
            future = future.orTimeout(1998, TimeUnit.MILLISECONDS);

            // Добавляем обработчик ошибки
            future = future.exceptionally(ex -> {
                System.out.println("Произошла ошибка: " + ex.getMessage());
                return "DEFAULT VALUE";
            });

            // Получаем результат (или default value, если ошибка)
            String result = future.get();
            System.out.println("Результат future: " + result);

        } catch (Exception e) {
            System.out.println("Главная ошибка: " + e.getMessage());
        } finally {
            // ВАЖНО: закрыть ExecutorService!
            executor.shutdown();
        }
    }
}

