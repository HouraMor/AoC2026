
package day01;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) throws IOException {

        Path path = Path.of("inputs/input01.txt");

        List<Integer> ids = readInput(path);

        Map<Integer, Integer> frequencies = countFrequencies(ids);

        List<Integer> topThree = findThreeByFrequency(frequencies, 1);
        List<Integer> leastThree = findThreeByFrequency(frequencies, -1);

        long result = calculateProduct(leastThree);

        //System.out.println("Top three IDs: " + topThree);
        System.out.println("Result: " + result);
    }

    private static List<Integer> readInput(Path path) throws IOException {
        return Files.readAllLines(path)
                .stream()
                .map(Integer::parseInt)
                .toList();
    }

    private static Map<Integer, Integer> countFrequencies(List<Integer> ids) {
        Map<Integer, Integer> frequencies = new HashMap<>();

        for (Integer id : ids) {
            frequencies.put(id, frequencies.getOrDefault(id, 0) + 1);
        }

        return frequencies;
    }

    private static List<Integer> findThreeByFrequency(
            Map<Integer, Integer> frequencies, int order) {

        Comparator<Map.Entry<Integer, Integer>> comparator =
                Map.Entry.comparingByValue();

        if (order == 1) {
            comparator = comparator.reversed();
        } else if (order != -1) {
            throw new IllegalArgumentException("Invalid sorting order");
        }

        return frequencies.entrySet()
                .stream()
                .sorted(comparator)
                .limit(3)
                .map(Map.Entry::getKey)
                .toList();
    }

    private static long calculateProduct(List<Integer> ids) {
        long product = 1;

        for (Integer id : ids) {
            product *= id;
        }

        return product;
    }
}
