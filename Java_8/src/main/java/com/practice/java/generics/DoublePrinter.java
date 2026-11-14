package com.practice.java.generics;

public class DoublePrinter {

    public static void main(String[] args) {
        Printer<Double> printer = new Printer<>(40.5d);
        printer.print();
    }
}
