package leetcode.heaps.lc_1834_single_threaded_cpu.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1834_SingleThreadedCpu}.
 * Problem: Single-Threaded CPU - https://leetcode.com/problems/single-threaded-cpu/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1834_SingleThreadedCpuTest {

    private final Solution1834_SingleThreadedCpu solution = new Solution1834_SingleThreadedCpu();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  tasks = [[1,2],[2,4],[3,2],[4,1]]
        // Output: [0,2,3,1]
        int[][] tasks = new int[][]{{1, 2}, {2, 4}, {3, 2}, {4, 1}};
        int[] expected = new int[]{0, 2, 3, 1};

        int[] actual = solution.getOrder(tasks);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  tasks = [[7,10],[7,12],[7,5],[7,4],[7,2]]
        // Output: [4,3,2,0,1]
        int[][] tasks = new int[][]{{7, 10}, {7, 12}, {7, 5}, {7, 4}, {7, 2}};
        int[] expected = new int[]{4, 3, 2, 0, 1};

        int[] actual = solution.getOrder(tasks);

        assertArrayEquals(expected, actual);
    }
}
