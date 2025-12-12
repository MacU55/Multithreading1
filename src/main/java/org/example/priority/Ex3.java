package org.example.priority;

public class Ex3 implements Runnable {
    @Override
    public void run() {
        System.out.println("Method run is running; thread name: " + Thread.currentThread().getName());

    }
}

class Main3 {
    public static void main(String[] args) {
        Thread thread = new Thread(new Ex3());
        thread.start(); // Method run is running; thread name: Thread-0
        //thread.run();// Method run is running; thread name: main - не запускать так. Только через start()

        System.out.println("Main thread is running; thread name:" + Thread.currentThread().getName() );
    }
}
