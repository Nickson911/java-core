package org.example;

import java.util.HashMap;
import java.util.Map;

public class ElementCounts {

    public static <T> Map<T, Integer> countsElement(T[] array) {
        Map<T, Integer> frequencyMap = new HashMap<>();

        for (T element : array) {
            frequencyMap.merge(element, 1, Integer::sum);
        }

        return frequencyMap;
    }
}
