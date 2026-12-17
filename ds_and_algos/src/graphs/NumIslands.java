package graphs;

import java.util.ArrayDeque;
import java.util.Queue;

public class NumIslands {
    public static void main(String[] args) {
    char[][] islands = {
        {'1','1','1','1','0'},
        {'1','1','0','1','0'},
        {'1','1','0','0','0'},
        {'0','0','0','0','0'}
    };
    numIslands(islands);
    }
    
    public static int numIslands(char[][] grid) {
        int count = 0;
        
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] == '1') {
                    count += 1;
                    callBfs(grid, i, j);
                }
            }
        }
        System.out.println(count);
        return count;
    }
    
    static void callBfs(char[][] grid, int i, int j) {
        if (i < 0 || i >= grid.length || j < 0 || j >= grid[i].length || grid[i][j] != '1') {
            return;
        }
        // A long island can overflow the call stack. Queue its land cells instead.
        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        Queue<int[]> queue = new ArrayDeque<>();
        grid[i][j] = '0';
        queue.add(new int[]{i, j});
        while (!queue.isEmpty()) {
            int[] cell = queue.remove();
            for (int[] direction : directions) {
                int r = cell[0] + direction[0];
                int c = cell[1] + direction[1];
                if (r >= 0 && r < grid.length && c >= 0 && c < grid[r].length && grid[r][c] == '1') {
                    grid[r][c] = '0';
                    queue.add(new int[]{r, c});
                }
            }
        }
    }
}
