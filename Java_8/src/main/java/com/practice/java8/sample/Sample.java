package com.practice.java8.sample;

import java.util.HashMap;
import java.util.Map;

public class Sample {
    public static void main(String args[]) {

        Map<Integer, String> map = new HashMap<>();
        String s1 = map.put(1, "Vijay");
        String s2 = map.put(1, "Adithya");

        System.out.println(map.get(1));
        System.out.println(s1);
        System.out.println(s2);

    }
}
