package org.example.sleepAndjoin;

public class Main5 {
    public static void main(String[] args) throws InterruptedException{
        Thread thread1 = new Thread(new MyRunnable());
        MyThread2 thread2 = new MyThread2();
        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();
        // метод main теперь будет ждать поока не выполнятся потоки thread1 и thread2
        // и только после их окончания, продолжит выполнение и выведет Konec


        System.out.println("Konec");
    }
}
