package leetcode.dp.lc_1643_kth_smallest_instructions.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1643_KthSmallestInstructions_Approach2}.
 * Problem: Kth Smallest Instructions - https://leetcode.com/problems/kth-smallest-instructions/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1643_KthSmallestInstructions_Approach2Test {

    private final Solution1643_KthSmallestInstructions_Approach2 solution = new Solution1643_KthSmallestInstructions_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  destination = [2,3], k = 1
        // Output: "HHHVV"
        int[] destination = new int[]{2, 3};
        int k = 1;
        String expected = "HHHVV";

        String actual = solution.kthSmallestPath(destination, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  destination = [2,3], k = 2
        // Output: "HHVHV"
        int[] destination = new int[]{2, 3};
        int k = 2;
        String expected = "HHVHV";

        String actual = solution.kthSmallestPath(destination, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  destination = [2,3], k = 3
        // Output: "HHVVH"
        int[] destination = new int[]{2, 3};
        int k = 3;
        String expected = "HHVVH";

        String actual = solution.kthSmallestPath(destination, k);

        assertEquals(expected, actual);
    }
}
