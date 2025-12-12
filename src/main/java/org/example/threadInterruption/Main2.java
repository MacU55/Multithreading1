package org.example.threadInterruption;

public class Main2 {

    public static void main(String[] args) {
        Thread thread = new Thread(()->{
            long sum = 0;
            for (long i = 0; i <= 1000_000_000; i++) {
                if(Thread.currentThread().isInterrupted()){
                    System.out.println("Thread is interrupted on i= " + i + ",and sum = " + sum);
                    return;
                }
                sum += i;
            }
            System.out.println("sum = " + sum);
        });

        thread.start();
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        thread.interrupt();
        System.out.println("thread interrupted");


    }
}
