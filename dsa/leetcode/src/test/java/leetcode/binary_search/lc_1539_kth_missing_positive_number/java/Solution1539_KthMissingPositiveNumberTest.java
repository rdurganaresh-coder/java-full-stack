package leetcode.binary_search.lc_1539_kth_missing_positive_number.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1539_KthMissingPositiveNumber}.
 * Problem: Kth Missing Positive Number - https://leetcode.com/problems/kth-missing-positive-number/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1539_KthMissingPositiveNumberTest {

    private final Solution1539_KthMissingPositiveNumber solution = new Solution1539_KthMissingPositiveNumber();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [2,3,4,7,11], k = 5
        // Output: 9
        int[] arr = new int[]{2, 3, 4, 7, 11};
        int k = 5;
        int expected = 9;

        int actual = solution.findKthPositive(arr, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [1,2,3,4], k = 2
        // Output: 6
        int[] arr = new int[]{1, 2, 3, 4};
        int k = 2;
        int expected = 6;

        int actual = solution.findKthPositive(arr, k);

        assertEquals(expected, actual);
    }
}
