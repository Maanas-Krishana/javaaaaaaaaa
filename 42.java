import java.util.*;

public class Main {
    public static void main(String[] args) {

        int[][] grid = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        List<List<Integer>> result = new ArrayList<>();

        for (int i = 0; i < grid.length; i++) {

            List<Integer> row = new ArrayList<>();

            for (int j = 0; j < grid[0].length; j++) {
                row.add(grid[i][j]);
            }

            result.add(row);
        }

        System.out.println(result);
    }
}
