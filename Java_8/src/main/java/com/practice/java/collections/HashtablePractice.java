package com.practice.java.collections;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;

public class HashtablePractice {

    public static void main(String[] args) {

        try {
            HashMap<Integer, String> map = new HashMap<Integer, String>();

            map.put(1, "Java");
            map.put(2, "Spring");

            Iterator<Integer> iterator = map.keySet().iterator();

            map.put(3, "Hibernate");

            while (iterator.hasNext()) {
                System.out.println(iterator.next());
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Exception Occurred: " + e);

        }

    }

}
