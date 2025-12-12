package org.example.synchronization;

public class ExampleSync2 {

    private static final Object lock = new Object();
    void callFromMobile() {
        synchronized (lock) {
            System.out.println("callFromMobile begins");
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("callFromMobile ends");
        }
    }

    void callFromSkype() {
        synchronized (lock) {
            System.out.println("callFromSkype begins");
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("callFromSkype ends");
        }
    }


    void callFromWhatsapp() {
        synchronized (lock) {
            System.out.println("callFromWhatsapp begins");
            try {
                Thread.sleep(7000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("callFromWhatsapp ends");
        }
    }

    public static void main(String[] args) {
        Thread mobileThread = new Thread(new CallerMobile());
        Thread skypeThread = new Thread(new CallerSkype());
        Thread whatsappThread = new Thread(new CallerWhatsapp());
        mobileThread.start();
        skypeThread.start();
        whatsappThread.start();
    }
}

class CallerMobile implements Runnable {
    @Override
    public void run() {
        new ExampleSync2().callFromMobile();
    }
}

class CallerSkype implements Runnable {
    @Override
    public void run() {
        new ExampleSync2().callFromSkype();
    }
}

class CallerWhatsapp implements Runnable {
    @Override
    public void run() {
        new ExampleSync2().callFromWhatsapp();
    }
}

class Lock{}


