package tasks;

// Написати програму для паралельного пошуку моди варіаційного ряду довжини n
// (значення, яке найчастіше зустрічається серед елементів числового масиву).

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Task1 {

    public static void main(String[] args) {
        int[] array = {1,2,2,3,4,5};

        int threadCount = 3;

        try {
            int mode = findModeParallel(array, threadCount);
            System.out.println("Mode: " + mode);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Error: " + e.getMessage());
        } catch (IllegalArgumentException | ExecutionException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static int findModeParallel(int[] array, int threadCount)
            throws InterruptedException, ExecutionException {

        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("Array must not be empty");
        }

        if (threadCount <= 0) {
            throw new IllegalArgumentException("Thread count must be greater than zero");
        }

        threadCount = Math.min(threadCount, array.length);

        try (ExecutorService executor = Executors.newFixedThreadPool(threadCount)) {
            List<Future<Map<Integer, Integer>>> results = new ArrayList<>();

            int partSize = array.length / threadCount;

            for (int i = 0; i < threadCount; i++) {
                int start = i * partSize;

                int end;

                if (i == threadCount - 1) {
                    end = array.length;
                } else {
                    end = start + partSize;
                }

                Callable<Map<Integer, Integer>> task = new FrequencyTask(array, start, end);

                results.add(executor.submit(task));
            }

            Map<Integer, Integer> totalFrequency = new HashMap<>();

            for (Future<Map<Integer, Integer>> future : results) {
                Map<Integer, Integer> localFrequency = future.get();

                for (Map.Entry<Integer, Integer> entry : localFrequency.entrySet()) {
                    int number = entry.getKey();
                    int count = entry.getValue();

                    totalFrequency.put(
                            number,
                            totalFrequency.getOrDefault(number, 0) + count
                    );
                }
            }

            int mode = array[0];
            int maxCount = 0;

            for (Map.Entry<Integer, Integer> entry : totalFrequency.entrySet()) {
                int number = entry.getKey();
                int count = entry.getValue();

                if (count > maxCount) {
                    maxCount = count;
                    mode = number;
                }
            }

            return mode;
        }
    }
}

class FrequencyTask implements Callable<Map<Integer, Integer>> {

    private final int[] array;
    private final int start;
    private final int end;

    public FrequencyTask(int[] array, int start, int end) {
        this.array = array;
        this.start = start;
        this.end = end;
    }

    @Override
    public Map<Integer, Integer> call() {
        Map<Integer, Integer> frequency = new HashMap<>();

        for (int i = start; i < end; i++) {
            int number = array[i];

            frequency.put(
                    number,
                    frequency.getOrDefault(number, 0) + 1
            );
        }

        return frequency;
    }
}