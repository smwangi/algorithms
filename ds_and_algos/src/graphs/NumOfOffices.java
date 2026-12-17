package graphs;

import java.util.ArrayDeque;
import java.util.Deque;

public class NumOfOffices {
    private static final int[][] DIRECTIONS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
    private static int column, row;
    public static void main(String[] args) {
        int[][] twoDArr = {
                {1, 1, 1, 1, 0},
                {0, 0, 0, 0, 0},
                {0, 0, 1, 0, 0},
                {0, 0, 0, 1, 1}};
        System.out.println(numIslands(twoDArr));
    }

    public static boolean check(int x, int y) {
        return x >= 0 && x < column && y >= 0 && y < row;
    }

    public static void dfs(int[][] grid, int x, int y) {
        if (x < 0 || x >= grid.length || y < 0 || y >= grid[x].length || grid[x][y] != 1) {
            return;
        }
        Deque<int[]> stack = new ArrayDeque<>();
        grid[x][y] = 0;
        stack.push(new int[]{x, y});
        while (!stack.isEmpty()) {
            int[] cell = stack.pop();
            for (int[] direction : DIRECTIONS) {
                int r = cell[0] + direction[0];
                int c = cell[1] + direction[1];
                if (r >= 0 && r < grid.length && c >= 0 && c < grid[r].length && grid[r][c] == 1) {
                    // Mark on discovery so two neighbors cannot push the same desk.
                    grid[r][c] = 0;
                    stack.push(new int[]{r, c});
                }
            }
        }
    }

    public static int numIslands(int[][] grid) {

        column = grid.length;
        row = column == 0 ? 0 : grid[0].length;

        int ans = 0;
        for (int i = 0; i < grid.length; ++i) {
            for (int j = 0; j < grid[i].length; ++j) {
                // This is an int grid: 1 is occupied, whereas the character '1' is 49.
                if (grid[i][j] == 1) {
                    ans++;
                    dfs(grid, i, j);
                }
            }
        }

        return ans;
    }
}
