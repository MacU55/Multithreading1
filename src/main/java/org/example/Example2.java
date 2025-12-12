package org.example;

import static java.lang.Thread.currentThread;

public class Example2 implements Runnable {

    @Override
    public void run() {
        for (int i=1; i <=1000; i++){
            System.out.println(currentThread().getName() + ": " + i);
        }

    }
}

class Main2{
    public static void main(String[] args) {
        Thread thread = new Thread(new Example2());
        thread.start();

        new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i=1; i <=500; i++){
                    System.out.println(currentThread().getName() + ": " + i + "runnable");
                }

            }
        }).start();


        new Thread(() -> {
            for (int i=1; i <=500; i++){
                System.out.println(currentThread().getName() + ": " + i + "runnableLambda");
            }
        }).start();
    }


}
