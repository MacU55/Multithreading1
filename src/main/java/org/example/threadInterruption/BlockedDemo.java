package org.example.threadInterruption;

public class BlockedDemo {
    private static Object lock = new Object();

    public static void main(String[] args) throws InterruptedException {
        Thread thread1 = new Thread(() -> {
            System.out.println(time() + " thread1: пытаюсь захватить lock");
            synchronized (lock) {
                System.out.println(time() + " thread1: ЗАХВАТИЛ lock, сплю 5 сек");
                sleep(5000);
                System.out.println(time() + " thread1: просыпаюсь, освобождаю lock");
            }
        });

        Thread thread2 = new Thread(() -> {
            System.out.println(time() + " thread2: пытаюсь захватить lock");
            synchronized (lock) {
                System.out.println(time() + " thread2: ЗАХВАТИЛ lock!");
            }
        });

        thread1.start();
        Thread.sleep(100);  // Даём thread1 захватить lock

        thread2.start();
        Thread.sleep(100);

        System.out.println(time() + " main: thread2 состояние = " + thread2.getState());
    }

    static String time() {
        return "[" + (System.currentTimeMillis() % 100000) + "ms]";
    }

    static void sleep(int ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) {}
    }
}
