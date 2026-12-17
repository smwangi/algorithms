package graphs;

import java.util.LinkedList;
import java.util.Queue;

/**
 * Find the first minute when no fresh oranges remain. A cell holds either
 * nothing (0), a fresh orange (1), or a rotten orange (2). In one minute,
 * rot can move one cell up, down, left, or right to a fresh orange. It cannot
 * move diagonally or cross an empty cell.
 *
 * <p><b>Think in snapshots.</b> Imagine taking a photo at the end of each
 * minute. An orange that was fresh in the previous photo can turn rotten in
 * this photo, but it cannot spread rot until the next photo. All initially
 * rotten oranges start together at minute zero. That is why this is called
 * multi-source breadth-first search: one queue tracks all the starting points.
 *
 * <p><b>Trace one row.</b> The confusing part is that the <b>grid contains
 * values</b>, but the <b>waiting list contains positions</b>. Let's label them:
 * <pre>
 * Column:  0  1  2  3  4    &larr; where the oranges are
 * Grid:    2  1  1  1  2    &larr; 2 means rotten, 1 means fresh
 * </pre>
 * So {@code [0, 4]} means <b>"the oranges at column 0 and column 4 are
 * ready to spread."</b> It does <em>not</em> mean the grid contains an
 * orange with value 4.
 *
 * <p><b>First minute:</b> Imagine drawing one arrow from each rotten
 * orange toward its fresh neighbor:
 * <pre>
 * Column:  0   1   2   3   4
 *          2 &rarr; 1   1   1 &larr; 2
 * </pre>
 * Column 0 turns column 1 rotten. At the same time, column 4 turns column
 * 3 rotten. The grid is now {@code 2 2 1 2 2}. The middle stays fresh:
 * getting from either end to the middle takes <b>two steps</b>, and only
 * one minute has passed.
 *
 * <p>The waiting list is now {@code [1, 3]}. Columns 0 and 4 are
 * <b>still rotten</b>; they're just no longer waiting, because we already
 * checked their neighbors.
 *
 * <p><b>Second minute:</b> Now columns 1 and 3 get their turn:
 * <pre>
 * Column:  0   1   2   3   4
 *          2   2 &rarr; 1 &larr; 2   2
 * </pre>
 * Both arrows point to <b>the same orange</b>. The code checks column 1
 * first and changes the middle orange from fresh to rotten. When it checks
 * column 3, the middle is already rotten, so nothing else changes. That's
 * what "only the first one changes it" means: <b>one orange turned rotten,
 * not two</b>.
 *
 * <p>The final waiting list {@code [2]} means "the middle orange could
 * spread next." But there are <b>zero fresh oranges left</b>, so we stop.
 * The answer is <b>2 minutes</b>: two oranges turned during the first
 * minute, and the last orange turned during the second.
 *
 * <p><b>Connect the picture to the Java.</b> Above, {@code [0, 4]} lists
 * two columns to save space. In the actual queue these are <em>two entries</em>:
 * {@code (row 0, column 0)} and {@code (row 0, column 4)}. An entry such as
 * {@code new int[]{0, 4}} is just <em>one</em> address. Looking up
 * {@code grid[0][4]} tells you what lives at that address: initially a 2.
 *
 * <p><b>How can one loop simulate two oranges spreading at once?</b>
 * Follow the queue during the first minute. The leftmost entry is next.
 * <pre>
 * Save size = 2.                  Waiting: [0, 4]   Fresh: 3
 * poll 0; mark 1 rotten; offer 1. Waiting: [4, 1]   Fresh: 2
 * poll 4; mark 3 rotten; offer 3. Waiting: [1, 3]   Fresh: 1
 * </pre>
 * {@code poll()} takes a position off the front; {@code offer()} puts a
 * position at the back. After two polls the saved batch is finished, even
 * though the queue isn't empty. Only now do we add one minute. If we kept
 * polling until the queue was empty instead, column 1 could infect column 2
 * in the very minute that column 1 became rotten.
 *
 * <p><b>Try a second row.</b> Here the addresses need both coordinates:
 * <pre>
 *           col 0   col 1
 * row 0       2       0
 * row 1       1       1
 * </pre>
 * From (0, 0), up and left leave the grid. Right is empty. Only down,
 * (1, 0), is fresh, so it turns at minute 1. From there, right reaches
 * (1, 1) at minute 2. Even though (1, 1) touches the starting orange
 * diagonally, diagonal moves are not in {@code directions}.
 *
 * <p><b>Why two stopping conditions?</b> A nonempty queue means someone
 * is waiting to spread; a positive fresh count means there is work left.
 * You need both to continue. With {@code [2, 0, 1]}, the first orange
 * checks the gap and finds nobody to infect. The queue empties with one
 * fresh orange left: return -1. With {@code [2, 0, 2]}, the queue starts
 * with two entries but nobody needs infecting: return 0 without a round.
 *
 * <p><b>Why is this the minimum?</b> Rot can cross at most one edge per
 * minute. Trying every eligible neighbor in each round reaches each orange
 * as early as any starting orange could reach it. The last fresh orange to
 * turn determines when the whole grid is done.
 *
 * <p><b>Rebuild it yourself.</b> Cover the method and answer these in order:
 * <ol>
 *   <li>Before time starts, which cells belong in the queue? What count
 *       would tell you when the job is done?</li>
 *   <li>As the queue grows, how will you remember where this minute ends?</li>
 *   <li>For each of four neighbors, what must be true before you change it?
 *       When two oranges share a neighbor, how will you avoid counting it twice?</li>
 *   <li>If the queue runs out but the count is still positive, what does that mean?</li>
 * </ol>
 * Test your reasoning on these single rows: {@code [2, 1, 1, 1]} takes
 * 3 minutes, {@code [2, 0, 1]} is impossible, and {@code [0, 2]} needs
 * 0 minutes because there was nothing fresh to start with.
 */
class RottingOranges {
    /**
     * Simulates one layer of spread per minute, marking the grid in place.
     * The initial scan visits every cell; after that, each orange enters
     * the queue at most once and checks four neighbors. Time and worst-case
     * queue space are both O(rows * columns).
     *
     * @param grid a rectangular grid with at least one row; newly rotten
     *             oranges are changed from 1 to 2 in this array
     * @return elapsed minutes, or -1 if any fresh orange is unreachable
     */
    public int orangesRotting(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        Queue<int[]> queue = new LinkedList<>();
        int freshOranges = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 2) {
                    queue.offer(new int[]{r, c});
                } else if (grid[r][c] == 1) {
                    freshOranges++;
                }
            }
        }

        // Each pair changes (row, column): down, up, right, left.
        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        int minutes = 0;
        // Trace [2, 1, 1] after minute 1: grid = [2, 2, 1], queue = [(0, 1)], freshOranges = 1.
        // Both conditions are true, so minute 2 starts with size = 1.
        while (!queue.isEmpty() && freshOranges > 0) {
            // Freeze the batch size: cells added during this batch must wait a minute.
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                int[] cell = queue.poll();
                int r = cell[0], c = cell[1];
                for (int[] direction : directions) {
                    int nr = r + direction[0], nc = c + direction[1];
                    if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] == 1) {
                        // In minute 2, (0, 1) looks right and finds the last fresh orange at (0, 2).
                        // Mark it immediately so no other neighbor counts it twice.
                        grid[nr][nc] = 2;
                        freshOranges--;
                        // Even when the count reaches 0, Java finishes this block.
                        // Adding (0, 2) to the queue does not give it a turn yet.
                        queue.offer(new int[]{nr, nc});
                    }
                }
            }
            // The one turn saved for minute 2 is over. Count that minute before
            // testing while again: the queue holds (0, 2), but 0 > 0 is false.
            minutes++;
        }

        return freshOranges == 0 ? minutes : -1;
    }
}