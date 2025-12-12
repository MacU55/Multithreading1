package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        SimpleThread1 s1 = new SimpleThread1();
        SimpleThread2 s2 = new SimpleThread2();
        s1.start();
        s2.start();

    }
}

class SimpleThread1 extends Thread {
   @Override
    public void run() {
        for (int i=1; i <=1000; i++){
            System.out.println(currentThread().getName() + ": " + i);
        }
    }
}

class SimpleThread2 extends Thread {
    @Override
    public void run() {
        for (int i=1000; i>0; i--){
            System.out.println(currentThread().getName() + ": " + i);
        }
    }
}