
package day02;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.HashMap;
import java.util.Map;

public class Main {

    private static final String COLORS = "roygbv";
    private static final char START_COLOR = 'r';

    public static void main(String[] args) throws IOException {

        Path path = Path.of("inputs/input02.txt");

        String program = readInput(path);

        // Part 1
        long resultPart1Queue = calculateTotalDistanceQueue(program);
        long resultPart1Modulo = calculateTotalDistanceModulo(program);

        // Part 2
        String rearranged = rearrangeProgram(program);

        long resultPart2Queue = calculateTotalDistanceQueue(rearranged);
        long resultPart2Modulo = calculateTotalDistanceModulo(rearranged);

        System.out.println("Part 1 (Queue): " + resultPart1Queue);
        System.out.println("Part 1 (Modulo): " + resultPart1Modulo);

        System.out.println("Part 2 (Queue): " + resultPart2Queue);
        System.out.println("Part 2 (Modulo): " + resultPart2Modulo);
    }

    private static String readInput(Path path) throws IOException {
        return Files.readString(path).strip();
    }

    // Approach 1: Circular Queue

    private static Queue<Character> initializeQueue() {
        Queue<Character> queue = new ArrayDeque<>();

        for (char color : COLORS.toCharArray()) {
            queue.offer(color);
        }

        return queue;
    }

    private static int calculateDistanceQueue(
            Queue<Character> queue, char targetColor) {

        int distance = 0;

        do {
            queue.offer(queue.poll());
            distance++;
        } while (queue.peek() != targetColor);

        return distance;
    }

    private static long calculateTotalDistanceQueue(String program) {

        Queue<Character> queue = initializeQueue();
        long totalDistance = 0;

        for (char targetColor : program.toCharArray()) {
            totalDistance += calculateDistanceQueue(queue, targetColor);
        }

        return totalDistance;
    }

    // Approach 2: Modular Arithmetic

    private static int calculateDistanceModulo(
            char currentColor, char targetColor) {

        int currentIndex = COLORS.indexOf(currentColor);
        int targetIndex = COLORS.indexOf(targetColor);

        int distance = (targetIndex - currentIndex + COLORS.length())
                % COLORS.length();

        return distance == 0 ? COLORS.length() : distance;
    }

    private static long calculateTotalDistanceModulo(String program) {

        char currentColor = START_COLOR;
        long totalDistance = 0;

        for (char targetColor : program.toCharArray()) {

            totalDistance += calculateDistanceModulo(
                    currentColor, targetColor);

            currentColor = targetColor;
        }

        return totalDistance;
    }
    private static Map<Character, Integer> countFrequencies(String program) {

        Map<Character, Integer> frequencies = new HashMap<>();

        for (char color : program.toCharArray()) {
            frequencies.merge(color, 1, Integer::sum);
        }

        return frequencies;
    }
    private static char findFurthestColor(
            char currentColor,
            Map<Character, Integer> frequencies) {

        char bestColor = currentColor;
        int maxDistance = 0;

        for (Map.Entry<Character, Integer> entry : frequencies.entrySet()) {

            char targetColor = entry.getKey();
            int remaining = entry.getValue();

            if (remaining <= 0) {
                continue;
            }

            int distance = calculateDistanceModulo(
                    currentColor, targetColor);

            if (distance > maxDistance) {
                maxDistance = distance;
                bestColor = targetColor;
            }
        }

        return bestColor;
    }
    private static String rearrangeProgram(String program) {

        Map<Character, Integer> frequencies = countFrequencies(program);

        StringBuilder rearranged = new StringBuilder(program.length());

        char currentColor = START_COLOR;

        for (int i = 0; i < program.length(); i++) {

            char bestColor = findFurthestColor(
                    currentColor, frequencies);

            rearranged.append(bestColor);

            frequencies.put(
                    bestColor, frequencies.get(bestColor) - 1);

            currentColor = bestColor;
        }

        return rearranged.toString();
    }
}
