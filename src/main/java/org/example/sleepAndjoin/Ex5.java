package org.example.sleepAndjoin;

public class Ex5 {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Main Thread begin working");
        Thread thread = new Thread(new Worker());
        System.out.println(thread.getState());
        thread.start();
        System.out.println(thread.getState());
        thread.join(400);
        System.out.println(thread.getState());
        System.out.println("Main Thread end working");
    }
}

class Worker implements Runnable {
    @Override
    public void run() {
        System.out.println("Worker begin work");
        try {
            Thread.sleep(800);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Worker finished work");


    }
}
