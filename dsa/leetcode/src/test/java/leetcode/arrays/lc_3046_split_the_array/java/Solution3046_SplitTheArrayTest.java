package leetcode.arrays.lc_3046_split_the_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3046_SplitTheArray}.
 * Problem: Split the Array - https://leetcode.com/problems/split-the-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3046_SplitTheArrayTest {

    private final Solution3046_SplitTheArray solution = new Solution3046_SplitTheArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,1,2,2,3,4]
        // Output: true
        int[] nums = new int[]{1, 1, 2, 2, 3, 4};
        boolean expected = true;

        boolean actual = solution.isPossibleToSplit(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,1,1,1]
        // Output: false
        int[] nums = new int[]{1, 1, 1, 1};
        boolean expected = false;

        boolean actual = solution.isPossibleToSplit(nums);

        assertEquals(expected, actual);
    }
}
