package leetcode.backtracking.lc_0949_largest_time_for_given_digits.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0949_LargestTimeForGivenDigits_Approach1}.
 * Problem: Largest Time for Given Digits - https://leetcode.com/problems/largest-time-for-given-digits/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0949_LargestTimeForGivenDigits_Approach1Test {

    private final Solution0949_LargestTimeForGivenDigits_Approach1 solution = new Solution0949_LargestTimeForGivenDigits_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [1,2,3,4]
        // Output: "23:41"
        int[] arr = new int[]{1, 2, 3, 4};
        String expected = "23:41";

        String actual = solution.largestTimeFromDigits(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [5,5,5,5]
        // Output: ""
        int[] arr = new int[]{5, 5, 5, 5};
        String expected = "";

        String actual = solution.largestTimeFromDigits(arr);

        assertEquals(expected, actual);
    }
}
