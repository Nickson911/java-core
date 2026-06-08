package org.example;

import java.util.Random;
import java.util.concurrent.CompletableFuture;

public class DataAggregator {
    private final Random random = new Random();

    private double fetchPrice(String productName) {
        sleep();
        if (random.nextInt(100) < 20) {
            throw new RuntimeException("Сервис цен недоступен");
        }
        return 500.0 + random.nextDouble() * 1000;
    }

    private String fetchDescription(String productName) {
        sleep();
        if (random.nextInt(100) < 20) {
            throw new RuntimeException("Сервис описаний недоступен");
        }
        return productName + " с гарантией 2 года";
    }

    private double fetchRating(String productName) {
        sleep();
        if (random.nextInt(100) < 20) {
            throw new RuntimeException("Сервис рейтингов недоступен");
        }
        return 1.0 + random.nextDouble() * 4.0;
    }

    private void sleep() {
        try {
            int seconds = 1 + random.nextInt(3);
            Thread.sleep(seconds * 1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public ProductInfo aggregateProductInfo(String productName) {
        CompletableFuture<Double> priceFuture = CompletableFuture
                .supplyAsync(() -> fetchPrice(productName))
                .exceptionally(ex -> 0.0);

        CompletableFuture<String> descriptionFuture = CompletableFuture
                .supplyAsync(() -> fetchDescription(productName))
                .exceptionally(ex -> "Нет данных");

        CompletableFuture<Double> ratingFuture = CompletableFuture
                .supplyAsync(() -> fetchRating(productName))
                .exceptionally(ex -> 0.0);

        return priceFuture
                .thenCombine(descriptionFuture, (price, desc) ->
                        new Object[]{price, desc})
                .thenCombine(ratingFuture, (arr, rating) ->
                        new ProductInfo(productName, (double) arr[0], (String) arr[1], rating))
                .join();
    }
}

