package org.example.manyTasksByOneThread;

import java.util.ArrayList;
import java.util.List;

/**
 * Пример демонстрирует concurrency на одном потоке:
 * один поток переключается между несколькими задачами,
 * выполняя их по частям (кооперативная многозадачность)
 */
public class TaskSwitchingExample {
    
    // Интерфейс для задачи, которая может выполняться по частям
    interface Task {
        /**
         * Выполняет один шаг задачи
         * @return true если задача ещё не завершена, false если завершена
         */
        boolean executeStep();
        
        String getName();
    }
    
    // Задача 1: вычисление суммы чисел
    static class SumTask implements Task {
        private final String name;
        private int current = 0;
        private final int target;
        private int sum = 0;
        
        SumTask(String name, int target) {
            this.name = name;
            this.target = target;
        }
        
        @Override
        public boolean executeStep() {
            if (current < target) {
                current++;
                sum += current;
                System.out.printf("[%s] Шаг %d: сумма = %d%n", name, current, sum);
                return true; // задача продолжается
            }
            System.out.printf("[%s] ЗАВЕРШЕНО! Итоговая сумма = %d%n", name, sum);
            return false; // задача завершена
        }
        
        @Override
        public String getName() {
            return name;
        }
    }
    
    // Задача 2: печать сообщений
    static class MessageTask implements Task {
        private final String name;
        private int step = 0;
        private final String[] messages = {
            "Привет", "из", "второй", "задачи", "!"
        };
        
        MessageTask(String name) {
            this.name = name;
        }
        
        @Override
        public boolean executeStep() {
            if (step < messages.length) {
                System.out.printf("[%s] %s%n", name, messages[step]);
                step++;
                return true;
            }
            System.out.printf("[%s] ЗАВЕРШЕНО!%n", name);
            return false;
        }
        
        @Override
        public String getName() {
            return name;
        }
    }
    
    // Задача 3: обратный отсчёт
    static class CountdownTask implements Task {
        private final String name;
        private int count;
        
        CountdownTask(String name, int start) {
            this.name = name;
            this.count = start;
        }
        
        @Override
        public boolean executeStep() {
            if (count > 0) {
                System.out.printf("[%s] Осталось: %d%n", name, count);
                count--;
                return true;
            }
            System.out.printf("[%s] ЗАВЕРШЕНО! Время вышло!%n", name);
            return false;
        }
        
        @Override
        public String getName() {
            return name;
        }
    }
    
    /**
     * Главный метод: один поток переключается между задачами
     */
    public static void main(String[] args) {
        System.out.println("=== Concurrency на одном потоке ===\n");
        System.out.println("Один поток будет переключаться между задачами,");
        System.out.println("выполняя их по частям (кооперативная многозадачность)\n");
        
        // Создаём список задач
        List<Task> tasks = new ArrayList<>();
        tasks.add(new SumTask("Задача-Сумма", 10));
        tasks.add(new MessageTask("Задача-Сообщения"));
        tasks.add(new CountdownTask("Задача-Отсчёт", 7));
        
        // Один поток выполняет все задачи, переключаясь между ними
        boolean allCompleted = false;
        int round = 0;
        
        while (!allCompleted) {
            round++;
            System.out.printf("\n--- Раунд %d ---%n", round);
            
            allCompleted = true;
            
            // Выполняем по одному шагу от каждой незавершённой задачи
            for (Task task : tasks) {
                if (task.executeStep()) {
                    allCompleted = false; // есть незавершённые задачи
                }
                
                // Небольшая задержка для наглядности
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }
        
        System.out.println("\n=== Все задачи выполнены одним потоком! ===");
    }
}

