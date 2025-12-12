package org.example.dataRace;

public class Example10 {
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

class Counter {
    static int counter = 0;
}

class Runner implements Runnable {

    public  void  increment() {
        Counter.counter++;
        System.out.print(Counter.counter + " ");
    }
    // c synchronized вывод: 1 2 3 4 5 6 7 8 9
    // без synchronized вывод: 3 2 5 6 2 7 8 4 9

    public void run() {
        for (int i = 0; i < 3; i++) {
            increment();
        }
    }

}
