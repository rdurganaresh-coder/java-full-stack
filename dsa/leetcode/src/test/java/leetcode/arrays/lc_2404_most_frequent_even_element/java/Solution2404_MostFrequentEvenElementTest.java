package leetcode.arrays.lc_2404_most_frequent_even_element.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2404_MostFrequentEvenElement}.
 * Problem: Most Frequent Even Element - https://leetcode.com/problems/most-frequent-even-element/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2404_MostFrequentEvenElementTest {

    private final Solution2404_MostFrequentEvenElement solution = new Solution2404_MostFrequentEvenElement();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [0,1,2,2,4,4,1]
        // Output: 2
        int[] nums = new int[]{0, 1, 2, 2, 4, 4, 1};
        int expected = 2;

        int actual = solution.mostFrequentEven(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [4,4,4,9,2,4]
        // Output: 4
        int[] nums = new int[]{4, 4, 4, 9, 2, 4};
        int expected = 4;

        int actual = solution.mostFrequentEven(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [29,47,21,41,13,37,25,7]
        // Output: -1
        int[] nums = new int[]{29, 47, 21, 41, 13, 37, 25, 7};
        int expected = -1;

        int actual = solution.mostFrequentEven(nums);

        assertEquals(expected, actual);
    }
}
