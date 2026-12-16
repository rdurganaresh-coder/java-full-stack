package leetcode.dp.lc_3388_count_beautiful_splits_in_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3388_CountBeautifulSplitsInAnArray_Approach1}.
 * Problem: Count Beautiful Splits in an Array - https://leetcode.com/problems/count-beautiful-splits-in-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3388_CountBeautifulSplitsInAnArray_Approach1Test {

    private final Solution3388_CountBeautifulSplitsInAnArray_Approach1 solution = new Solution3388_CountBeautifulSplitsInAnArray_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,1,2,1]
        // Output: 2
        int[] nums = new int[]{1, 1, 2, 1};
        int expected = 2;

        int actual = solution.beautifulSplits(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,4]
        // Output: 0
        int[] nums = new int[]{1, 2, 3, 4};
        int expected = 0;

        int actual = solution.beautifulSplits(nums);

        assertEquals(expected, actual);
    }
}
