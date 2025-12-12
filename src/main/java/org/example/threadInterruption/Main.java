package org.example.threadInterruption;

public class Main {

    public static void main(String[] args) {
        Thread thread = new Thread(()->{
            int sum = 0;
            for (int i = 0; i <= 1000; i++) {
                sum += i;
            }
            System.out.println("sum = " + sum);
        });

        thread.start();
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
            throw new RuntimeException(e);
        }
        thread.interrupt();
        System.out.println("thread interrupted");
    }
}
