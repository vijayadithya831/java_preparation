package com.practice.java8.streams.tutorial;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ToListMethodExample {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(10, 20, 30, 40);

        List<Integer> result1 = new ArrayList<Integer>();



        for (Integer number : numbers) {
            if (number > 20) {
                result1.add(number);
            }
        }

        List<Integer> result2 = numbers.stream()
                .filter(n -> n > 20)
                .toList();

        System.out.println(result1);
        System.out.println(result2);

    }
}
