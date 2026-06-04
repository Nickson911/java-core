package org.example;

interface Function<T> {
    T apply(T o);
}

public class Main {
    public static void main(String[] args) {
        Integer[] numbers = {1, 2, 3, 4, 5};
        Function<Integer> square = x -> x * x;
        Integer[] squared = arrayMapping(numbers, square);
        for (Integer num : squared) {
            System.out.println(num);
        }
    }

    public static <T> T[] arrayMapping(T[] array, Function<T> function) {
        T[] result = array.clone();
        for (int i = 0; i < result.length; i++) {
            result[i] = function.apply(result[i]);
        }
        return result;
    }
}