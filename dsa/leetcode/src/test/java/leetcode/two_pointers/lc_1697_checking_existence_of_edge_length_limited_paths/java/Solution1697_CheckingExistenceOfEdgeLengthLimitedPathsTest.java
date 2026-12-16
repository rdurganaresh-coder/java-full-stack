package leetcode.two_pointers.lc_1697_checking_existence_of_edge_length_limited_paths.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1697_CheckingExistenceOfEdgeLengthLimitedPaths}.
 * Problem: Checking Existence of Edge Length Limited Paths - https://leetcode.com/problems/checking-existence-of-edge-length-limited-paths/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1697_CheckingExistenceOfEdgeLengthLimitedPathsTest {

    private final Solution1697_CheckingExistenceOfEdgeLengthLimitedPaths solution = new Solution1697_CheckingExistenceOfEdgeLengthLimitedPaths();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3, edgeList = [[0,1,2],[1,2,4],[2,0,8],[1,0,16]], queries = [[0,1,2],[0,2,5]]
        // Output: [false,true]
        int n = 3;
        int[][] edgeList = new int[][]{{0, 1, 2}, {1, 2, 4}, {2, 0, 8}, {1, 0, 16}};
        int[][] queries = new int[][]{{0, 1, 2}, {0, 2, 5}};
        boolean[] expected = new boolean[]{false, true};

        boolean[] actual = solution.distanceLimitedPathsExist(n, edgeList, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 5, edgeList = [[0,1,10],[1,2,5],[2,3,9],[3,4,13]], queries = [[0,4,14],[1,4,13]]
        // Output: [true,false]
        int n = 5;
        int[][] edgeList = new int[][]{{0, 1, 10}, {1, 2, 5}, {2, 3, 9}, {3, 4, 13}};
        int[][] queries = new int[][]{{0, 4, 14}, {1, 4, 13}};
        boolean[] expected = new boolean[]{true, false};

        boolean[] actual = solution.distanceLimitedPathsExist(n, edgeList, queries);

        assertArrayEquals(expected, actual);
    }
}
