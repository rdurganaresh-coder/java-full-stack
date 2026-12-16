package leetcode.dp.lc_3316_find_maximum_removals_from_source_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3316_FindMaximumRemovalsFromSourceString}.
 * Problem: Find Maximum Removals From Source String - https://leetcode.com/problems/find-maximum-removals-from-source-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3316_FindMaximumRemovalsFromSourceStringTest {

    private final Solution3316_FindMaximumRemovalsFromSourceString solution = new Solution3316_FindMaximumRemovalsFromSourceString();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  source = "abbaa", pattern = "aba", targetIndices = [0,1,2]
        // Output: 1
        String source = "abbaa";
        String pattern = "aba";
        int[] targetIndices = new int[]{0, 1, 2};
        int expected = 1;

        int actual = solution.maxRemovals(source, pattern, targetIndices);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  source = "bcda", pattern = "d", targetIndices = [0,3]
        // Output: 2
        String source = "bcda";
        String pattern = "d";
        int[] targetIndices = new int[]{0, 3};
        int expected = 2;

        int actual = solution.maxRemovals(source, pattern, targetIndices);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  source = "dda", pattern = "dda", targetIndices = [0,1,2]
        // Output: 0
        String source = "dda";
        String pattern = "dda";
        int[] targetIndices = new int[]{0, 1, 2};
        int expected = 0;

        int actual = solution.maxRemovals(source, pattern, targetIndices);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 4")
    void example4() {
        // Input:  source = "yeyeykyded", pattern = "yeyyd", targetIndices = [0,2,3,4]
        // Output: 2
        String source = "yeyeykyded";
        String pattern = "yeyyd";
        int[] targetIndices = new int[]{0, 2, 3, 4};
        int expected = 2;

        int actual = solution.maxRemovals(source, pattern, targetIndices);

        assertEquals(expected, actual);
    }
}
