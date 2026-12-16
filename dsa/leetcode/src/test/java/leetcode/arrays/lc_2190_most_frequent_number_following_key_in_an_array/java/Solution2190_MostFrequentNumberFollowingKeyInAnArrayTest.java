package leetcode.arrays.lc_2190_most_frequent_number_following_key_in_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2190_MostFrequentNumberFollowingKeyInAnArray}.
 * Problem: Most Frequent Number Following Key In an Array - https://leetcode.com/problems/most-frequent-number-following-key-in-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2190_MostFrequentNumberFollowingKeyInAnArrayTest {

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,100,200,1,100], key = 1
        // Output: 100
        int[] nums = new int[]{1, 100, 200, 1, 100};
        int key = 1;
        int expected = 100;

        int actual = Solution2190_MostFrequentNumberFollowingKeyInAnArray.mostFrequent(nums, key);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,2,2,2,3], key = 2
        // Output: 2
        int[] nums = new int[]{2, 2, 2, 2, 3};
        int key = 2;
        int expected = 2;

        int actual = Solution2190_MostFrequentNumberFollowingKeyInAnArray.mostFrequent(nums, key);

        assertEquals(expected, actual);
    }
}
