package org.example.volatil;

public class Volatil extends Thread {
    boolean b = true;

    @Override
    public void run() {
        int counter = 0;
        while (b){
            counter++;
        }
        System.out.println("loop is finished, counter: " + counter);
    }

    public static void main(String[] args) throws InterruptedException {
        Volatil volatil = new Volatil();
        volatil.start();
        Thread.sleep(3000);
        System.out.println("In 3 seconds it is time to wake up");
        volatil.b = false;
        volatil.join();
        System.out.println("end of program");
    }


}
