package org.example.threadInterruption;

public class Main3 {
    public static void main(String[] args) throws InterruptedException {
        Thread thread = new Thread(()-> {
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                System.out.print("поток" + Thread.currentThread().getName() +  " был разбужен" + "\n" );
            }
        });

        thread.start();
        thread.interrupt();
    }
}
