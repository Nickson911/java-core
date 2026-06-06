package org.example;

import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Integer[] numbers = {5, 2, 3, 1, 5, 1, 4, 4, 1};
        Map<Integer, Integer> numberFrequency = ElementCounts.countsElement(numbers);
        System.out.println("Частота чисел: " + numberFrequency);

    }
}

