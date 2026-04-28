/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package Multithreading;

/*
 * Topic: Multithreading basics.
 * Important 1: A thread runs work independently and `start()` launches it on a separate execution path.
 * Important 2: `join()` is important because it lets the main thread wait for other threads to finish.
 */
public class ThreadDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread reportThread = new Thread(new ReportTask(), "report-thread");
        Thread emailThread = new Thread(() -> System.out.println("Sending email on: " + Thread.currentThread().getName()),
                "email-thread");
        reportThread.start();
        emailThread.start();

        reportThread.join();
        emailThread.join();

        System.out.println("Main thread finished after both tasks completed.");
    }
}

class ReportTask implements Runnable {
    @Override
    public void run() {
        System.out.println("Generating report on: " + Thread.currentThread().getName());
    }
}
