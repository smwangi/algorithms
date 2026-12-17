package graphs;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GraphGridTest {
    @Test
    void countsOrthogonalOfficesInAnIntegerGrid() {
        int[][] offices = {
                {1, 0, 1, 0, 0},
                {1, 1, 1, 0, 0},
                {0, 0, 0, 1, 1}
        };
        assertEquals(2, NumOfOffices.numIslands(offices));
        assertEquals(0, NumOfOffices.numIslands(offices));
    }

    @Test
    void longIslandDoesNotNeedOneStackFramePerCell() {
        char[] row = new char[30_000];
        Arrays.fill(row, '1');
        assertEquals(1, NumIslands.numIslands(new char[][]{row}));
    }

    @Test
    void tracksActualKeyLettersAndAllowsRevisitingAfterUnlocking() {
        ShortestPathToGetAllKeys maze = new ShortestPathToGetAllKeys();
        assertEquals(4, maze.shortestPathAllKeys(new String[]{"c@Cf"}));
        assertEquals(0, maze.shortestPathAllKeys(new String[]{"@."}));
        assertEquals(-1, maze.shortestPathAllKeys(new String[]{"@Cc"}));
    }
}
