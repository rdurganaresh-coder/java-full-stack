package leetcode.trees.lc_1766_tree_of_coprimes.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1766_TreeOfCoprimes}.
 * Problem: Tree of Coprimes - https://leetcode.com/problems/tree-of-coprimes/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1766_TreeOfCoprimesTest {

    private final Solution1766_TreeOfCoprimes solution = new Solution1766_TreeOfCoprimes();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,3,3,2], edges = [[0,1],[1,2],[1,3]]
        // Output: [-1,0,0,1]
        int[] nums = new int[]{2, 3, 3, 2};
        int[][] edges = new int[][]{{0, 1}, {1, 2}, {1, 3}};
        int[] expected = new int[]{-1, 0, 0, 1};

        int[] actual = solution.getCoprimes(nums, edges);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [5,6,10,2,3,6,15], edges = [[0,1],[0,2],[1,3],[1,4],[2,5],[2,6]]
        // Output: [-1,0,-1,0,0,0,-1]
        int[] nums = new int[]{5, 6, 10, 2, 3, 6, 15};
        int[][] edges = new int[][]{{0, 1}, {0, 2}, {1, 3}, {1, 4}, {2, 5}, {2, 6}};
        int[] expected = new int[]{-1, 0, -1, 0, 0, 0, -1};

        int[] actual = solution.getCoprimes(nums, edges);

        assertArrayEquals(expected, actual);
    }
}
