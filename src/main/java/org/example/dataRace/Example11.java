package org.example.dataRace;

public class Example11 {
    public static int counter = 0;
    public static synchronized void incrementCounter() {counter++;}
    // без synchronized будет race condition и соотв результат не 2000000, а каждый запуск - разный результат

    public static void main(String[] args) throws InterruptedException {

        Runner2 runner = new Runner2();
        Thread thread1 = new Thread(runner);
        Thread thread2 = new Thread(runner);
        thread1.start();
        thread2.start();
        thread1.join();
        thread2.join();

        System.out.println("Counter: " + counter);


    }
}

class Runner2 implements Runnable {

    @Override
    public void run() {
        for (int i = 0; i < 1000000; i++) {
            Example11.incrementCounter();
        }
    }
}
