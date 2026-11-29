package com.practice.java.collections;

import java.util.Hashtable;
import java.util.Map;

public class HashtablePractice {

    public static void main(String[] args) {

        Map<String, String> table = new Hashtable<>();

        table.put("Name", "Vijay");
        table.put("Age", "24");

        System.out.println("table: " + table);

    }

}
