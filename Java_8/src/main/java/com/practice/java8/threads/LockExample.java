package com.practice.java8.threads;

import java.util.concurrent.locks.ReentrantLock;

public class LockExample {

    static ReentrantLock lock1 = new ReentrantLock();
    static ReentrantLock lock2 = new ReentrantLock();

    public static void main(String[] args) {

        boolean acquired1 = false;
        boolean acquired2 = false;

        try {

            acquired1 = lock1.tryLock();

            acquired2 = lock2.tryLock();

            if (acquired1 && acquired2) {

                System.out.println("Both locks acquired");

                // Perform operations

            } else {

                System.out.println("Could not acquire both locks");

            }

        } finally {

            if (acquired2) {
                lock2.unlock();
            }

            if (acquired1) {
                lock1.unlock();
            }
        }
    }
}