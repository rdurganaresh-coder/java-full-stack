package leetcode.binary_search.lc_1838_frequency_of_the_most_frequent_element.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1838_FrequencyOfTheMostFrequentElement_Approach2}.
 * Problem: Frequency of the Most Frequent Element - https://leetcode.com/problems/frequency-of-the-most-frequent-element/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1838_FrequencyOfTheMostFrequentElement_Approach2Test {

    private final Solution1838_FrequencyOfTheMostFrequentElement_Approach2 solution = new Solution1838_FrequencyOfTheMostFrequentElement_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,4], k = 5
        // Output: 3
        int[] nums = new int[]{1, 2, 4};
        int k = 5;
        int expected = 3;

        int actual = solution.maxFrequency(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,4,8,13], k = 5
        // Output: 2
        int[] nums = new int[]{1, 4, 8, 13};
        int k = 5;
        int expected = 2;

        int actual = solution.maxFrequency(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [3,9,6], k = 2
        // Output: 1
        int[] nums = new int[]{3, 9, 6};
        int k = 2;
        int expected = 1;

        int actual = solution.maxFrequency(nums, k);

        assertEquals(expected, actual);
    }
}
