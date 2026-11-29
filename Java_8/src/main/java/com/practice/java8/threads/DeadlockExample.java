package com.practice.java8.threads;


public class DeadlockExample {

    private static final Object lock1 = new Object();
    private static final Object lock2 = new Object();

    public static void main(String[] args) {

        Thread t1 = new Thread(() -> {

            synchronized (lock1) {

                System.out.println("Thread A acquired lock1");

                synchronized (lock2) {

                    System.out.println("Thread A acquired lock2");

                }
            }
        });

        Thread t2 = new Thread(() -> {

            synchronized (lock1) {

                System.out.println("Thread B acquired lock1");

                synchronized (lock2) {

                    System.out.println("Thread B acquired lock2");

                }
            }
        });

        t1.start();
        t2.start();
    }
}