package org.example.manyTasksByOneThread;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Пример Event Loop - паттерн, где один поток обрабатывает очередь задач
 * (используется в Node.js, веб-серверах и т.д.)
 */
public class EventLoopExample {
    
    // Простая задача
    interface RunnableTask {
        void run();
    }
    
    // Event Loop - один поток обрабатывает очередь задач
    static class EventLoop {
        private final Queue<RunnableTask> taskQueue = new ArrayDeque<>();
        private volatile boolean running = true;
        private final AtomicInteger taskCounter = new AtomicInteger(0);
        
        // Добавить задачу в очередь
        public void submit(RunnableTask task) {
            synchronized (taskQueue) {
                taskQueue.offer(task);
                taskQueue.notify(); // будим event loop если он ждёт
            }
        }
        
        // Запустить event loop в текущем потоке
        public void run() {
            System.out.println("[EventLoop] Запущен");
            
            while (running || !taskQueue.isEmpty()) {
                RunnableTask task = null;
                
                // Берём задачу из очереди
                synchronized (taskQueue) {
                    while (taskQueue.isEmpty() && running) {
                        try {
                            taskQueue.wait(100); // ждём новые задачи
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            return;
                        }
                    }
                    task = taskQueue.poll();
                }
                
                // Выполняем задачу
                if (task != null) {
                    int taskNum = taskCounter.incrementAndGet();
                    System.out.printf("[EventLoop] Выполняю задачу #%d%n", taskNum);
                    task.run();
                    System.out.printf("[EventLoop] Задача #%d завершена%n%n", taskNum);
                }
            }
            
            System.out.println("[EventLoop] Остановлен");
        }
        
        // Остановить event loop
        public void stop() {
            running = false;
            synchronized (taskQueue) {
                taskQueue.notify();
            }
        }
    }
    
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Event Loop: Concurrency на одном потоке ===\n");
        
        EventLoop eventLoop = new EventLoop();
        
        // Запускаем event loop в отдельном потоке
        Thread loopThread = new Thread(eventLoop::run);
        loopThread.start();
        
        // Добавляем задачи в очередь (можно из разных потоков!)
        System.out.println("Добавляю задачи в очередь...\n");
        
        // Задача 1: вычисления
        eventLoop.submit(() -> {
            System.out.println("[Задача 1] Начинаю вычисления...");
            int sum = 0;
            for (int i = 1; i <= 1000; i++) {
                sum += i;
            }
            System.out.println("[Задача 1] Сумма от 1 до 1000 = " + sum);
        });
        
        // Задача 2: задержка
        eventLoop.submit(() -> {
            System.out.println("[Задача 2] Начинаю работу...");
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.println("[Задача 2] Работа завершена");
        });
        
        // Задача 3: печать
        eventLoop.submit(() -> {
            System.out.println("[Задача 3] Печатаю сообщения:");
            for (int i = 1; i <= 3; i++) {
                System.out.println("[Задача 3] Сообщение " + i);
            }
        });
        
        // Задача 4: вложенные задачи (добавляет новые задачи в очередь)
        eventLoop.submit(() -> {
            System.out.println("[Задача 4] Создаю подзадачи...");
            eventLoop.submit(() -> {
                System.out.println("[Подзадача 4.1] Выполняюсь");
            });
            eventLoop.submit(() -> {
                System.out.println("[Подзадача 4.2] Выполняюсь");
            });
        });
        
        // Ждём немного, чтобы все задачи выполнились
        Thread.sleep(2000);
        
        // Останавливаем event loop
        eventLoop.stop();
        loopThread.join();
        
        System.out.println("\n=== Все задачи выполнены одним потоком через Event Loop ===");
    }
}

