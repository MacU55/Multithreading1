package org.example.synchronization;

public class ExampleSync1 {
    public static void main(String[] args) {

        Runner runner1 = new Runner();
        Thread t1 = new Thread(runner1);
        Thread t2 = new Thread(runner1);
        Thread t3 = new Thread(runner1);
        t1.start();
        t2.start();
        t3.start();
    }
}

class Counter2 {
    static int counter = 0;
}

class Runner implements Runnable {

    private void doWork2(){
        System.out.println("Hello!");
    }

    public void doWork1() {

        synchronized (this) {
            doWork2();
            Counter2.counter++;
            System.out.print(Counter2.counter + " ");
        }
    }
    // synchronized (this) - this - это монитор объекта который будет использоваться для синхронизации

    public void run() {
        for (int i = 0; i < 3; i++) {
            doWork1();
        }
    }

}
