package leetcode.design.lc_2612_minimum_reverse_operations.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2612_MinimumReverseOperations}.
 * Problem: Minimum Reverse Operations - https://leetcode.com/problems/minimum-reverse-operations/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2612_MinimumReverseOperationsTest {

    private final Solution2612_MinimumReverseOperations solution = new Solution2612_MinimumReverseOperations();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4, p = 0, banned = [1,2], k = 4
        // Output: [0,-1,-1,1]
        int n = 4;
        int p = 0;
        int[] banned = new int[]{1, 2};
        int k = 4;
        int[] expected = new int[]{0, -1, -1, 1};

        int[] actual = solution.minReverseOperations(n, p, banned, k);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 5, p = 0, banned = [2,4], k = 3
        // Output: [0,-1,-1,-1,-1]
        int n = 5;
        int p = 0;
        int[] banned = new int[]{2, 4};
        int k = 3;
        int[] expected = new int[]{0, -1, -1, -1, -1};

        int[] actual = solution.minReverseOperations(n, p, banned, k);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 4, p = 2, banned = [0,1,3], k = 1
        // Output: [-1,-1,0,-1]
        int n = 4;
        int p = 2;
        int[] banned = new int[]{0, 1, 3};
        int k = 1;
        int[] expected = new int[]{-1, -1, 0, -1};

        int[] actual = solution.minReverseOperations(n, p, banned, k);

        assertArrayEquals(expected, actual);
    }
}
