package leetcode.trees.lc_0406_queue_reconstruction_by_height.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0406_QueueReconstructionByHeight}.
 * Problem: Queue Reconstruction by Height - https://leetcode.com/problems/queue-reconstruction-by-height/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0406_QueueReconstructionByHeightTest {

    private final Solution0406_QueueReconstructionByHeight solution = new Solution0406_QueueReconstructionByHeight();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  people = [[7,0],[4,4],[7,1],[5,0],[6,1],[5,2]]
        // Output: [[5,0],[7,0],[5,2],[6,1],[4,4],[7,1]]
        int[][] people = new int[][]{{7, 0}, {4, 4}, {7, 1}, {5, 0}, {6, 1}, {5, 2}};
        int[][] expected = new int[][]{{5, 0}, {7, 0}, {5, 2}, {6, 1}, {4, 4}, {7, 1}};

        int[][] actual = solution.reconstructQueue(people);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  people = [[6,0],[5,0],[4,0],[3,2],[2,2],[1,4]]
        // Output: [[4,0],[5,0],[2,2],[3,2],[1,4],[6,0]]
        int[][] people = new int[][]{{6, 0}, {5, 0}, {4, 0}, {3, 2}, {2, 2}, {1, 4}};
        int[][] expected = new int[][]{{4, 0}, {5, 0}, {2, 2}, {3, 2}, {1, 4}, {6, 0}};

        int[][] actual = solution.reconstructQueue(people);

        assertArrayEquals(expected, actual);
    }
}
