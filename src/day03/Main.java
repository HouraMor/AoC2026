
package day03;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {

    private static final char TREE = '#';

    public static void main(String[] args) throws IOException {

        Path path = Path.of("inputs/input03.txt");

        char[][] grid = readInput(path);

        long result = countSquares(grid);

        System.out.println("Part 1: " + result);
    }

    private static char[][] readInput(Path path) throws IOException {

        return Files.readAllLines(path)
                .stream()
                .map(String::toCharArray)
                .toArray(char[][]::new);
    }

    private static Map<Integer, List<Integer>> extractTreesByRow(
            char[][] grid) {

        Map<Integer, List<Integer>> treesByRow = new HashMap<>();

        for (int row = 0; row < grid.length; row++) {

            for (int col = 0; col < grid[row].length; col++) {

                if (grid[row][col] == TREE) {

                    treesByRow
                            .computeIfAbsent(row, key -> new ArrayList<>())
                            .add(col);
                }
            }
        }

        return treesByRow;
    }

    private static long countSquares(char[][] grid) {

        Map<Integer, List<Integer>> treesByRow =
                extractTreesByRow(grid);

        long count = 0;

        for (Map.Entry<Integer, List<Integer>> entry
                : treesByRow.entrySet()) {

            int row = entry.getKey();
            List<Integer> columns = entry.getValue();

            for (int i = 0; i < columns.size(); i++) {

                for (int j = i + 1; j < columns.size(); j++) {

                    int col1 = columns.get(i);
                    int col2 = columns.get(j);

                    int size = col2 - col1;
                    int bottomRow = row + size;

                    if (bottomRow >= grid.length) {
                        break;
                    }

                    if (grid[bottomRow][col1] == TREE
                            && grid[bottomRow][col2] == TREE) {

                        count++;
                    }
                }
            }
        }

        return count;
    }
}
