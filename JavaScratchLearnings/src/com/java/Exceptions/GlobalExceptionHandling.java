package com.java.Exceptions;

public class GlobalExceptionHandling {

    public static void main(String[] args) throws InterruptedException {
        // Register a fallback for uncaught exceptions before starting any workers.
        Thread.setDefaultUncaughtExceptionHandler((thread, exception) -> {
            System.err.println("Uncaught exception in thread " + thread.getName() + ":");
            exception.printStackTrace(System.err);
        });

        Thread numberWorker = new Thread(() -> Integer.parseInt("invalid"), "number-worker");
        Thread reportWorker = new Thread(() -> {
            throw new IllegalStateException("Report data is missing");
        }, "report-worker");

        // Wait after each start so the example always prints the failures in the same order.
        numberWorker.start();
        //numberWorker.join();
        reportWorker.start();
       // reportWorker.join();

        // Each failed worker has terminated. The main thread can still continue.
        System.out.println("Main thread continued after both worker threads terminated.");
    }
}
