package org.example.synchronization;

import java.util.concurrent.locks.ReentrantLock;

public class ExampleReentrantLock {
    private final ReentrantLock lock = new ReentrantLock();

    void callFromMobile() {
        lock.lock();  // захватываем блокировку
        try {
            System.out.println("callFromMobile begins");
            Thread.sleep(3000);
            System.out.println("callFromMobile ends");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        } finally {
            lock.unlock();  // ОБЯЗАТЕЛЬНО освобождаем в finally!
        }
    }

    void callFromSkype() {
        lock.lock();
        try {
            System.out.println("callFromSkype begins");
            Thread.sleep(5000);
            System.out.println("callFromSkype ends");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        } finally {
            lock.unlock();
        }
    }

    void callFromWhatsapp() {
        lock.lock();
        try {
            System.out.println("callFromWhatsapp begins");
            Thread.sleep(7000);
            System.out.println("callFromWhatsapp ends");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        } finally {
            lock.unlock();
        }
    }

    public static void main(String[] args) {
        ExampleReentrantLock sharedInstance = new ExampleReentrantLock();

        Thread mobileThread = new Thread(() -> sharedInstance.callFromMobile());
        Thread skypeThread = new Thread(() -> sharedInstance.callFromSkype());
        Thread whatsappThread = new Thread(() -> sharedInstance.callFromWhatsapp());

        mobileThread.start();
        skypeThread.start();
        whatsappThread.start();
    }
}

