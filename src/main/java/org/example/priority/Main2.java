package org.example.priority;

public class Main2 {

    public static void main(String[] args) {
        new Thread(()-> System.out.println("Default Thread name: " +
            Thread.currentThread().getName() + "; " + "Default thread priority: " +
             Thread.currentThread().getPriority())).start();

        Thread thread = new Thread();
        thread.setName("SuperThread");
        thread.setPriority(Thread.MAX_PRIORITY);

        System.out.println("Thread name: " +
            thread.getName() + "; " + "thread priority: " +
            thread.getPriority());
    }
}
