package leetcode.arrays.lc_1207_unique_number_of_occurrences.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1207_UniqueNumberOfOccurrences_Approach2}.
 * Problem: Unique Number of Occurrences - https://leetcode.com/problems/unique-number-of-occurrences/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1207_UniqueNumberOfOccurrences_Approach2Test {

    private final Solution1207_UniqueNumberOfOccurrences_Approach2 solution = new Solution1207_UniqueNumberOfOccurrences_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [1,2,2,1,1,3]
        // Output: true
        int[] arr = new int[]{1, 2, 2, 1, 1, 3};
        boolean expected = true;

        boolean actual = solution.uniqueOccurrences(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [1,2]
        // Output: false
        int[] arr = new int[]{1, 2};
        boolean expected = false;

        boolean actual = solution.uniqueOccurrences(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  arr = [-3,0,1,-3,1,1,1,-3,10,0]
        // Output: true
        int[] arr = new int[]{-3, 0, 1, -3, 1, 1, 1, -3, 10, 0};
        boolean expected = true;

        boolean actual = solution.uniqueOccurrences(arr);

        assertEquals(expected, actual);
    }
}
