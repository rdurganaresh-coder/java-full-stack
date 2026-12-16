package leetcode.trees.lc_3043_find_the_length_of_the_longest_common_prefix.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach3}.
 * Problem: Find the Length of the Longest Common Prefix - https://leetcode.com/problems/find-the-length-of-the-longest-common-prefix/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach3Test {

    private final Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach3 solution = new Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr1 = [1,10,100], arr2 = [1000]
        // Output: 3
        int[] arr1 = new int[]{1, 10, 100};
        int[] arr2 = new int[]{1000};
        int expected = 3;

        int actual = solution.longestCommonPrefix(arr1, arr2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr1 = [1,2,3], arr2 = [4,4,4]
        // Output: 0
        int[] arr1 = new int[]{1, 2, 3};
        int[] arr2 = new int[]{4, 4, 4};
        int expected = 0;

        int actual = solution.longestCommonPrefix(arr1, arr2);

        assertEquals(expected, actual);
    }
}
