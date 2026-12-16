package leetcode.arrays.lc_0747_largest_number_at_least_twice_of_others.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0747_LargestNumberAtLeastTwiceOfOthers}.
 * Problem: Largest Number At Least Twice of Others - https://leetcode.com/problems/largest-number-at-least-twice-of-others/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0747_LargestNumberAtLeastTwiceOfOthersTest {

    private final Solution0747_LargestNumberAtLeastTwiceOfOthers solution = new Solution0747_LargestNumberAtLeastTwiceOfOthers();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,6,1,0]
        // Output: 1
        int[] nums = new int[]{3, 6, 1, 0};
        int expected = 1;

        int actual = solution.dominantIndex(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,4]
        // Output: -1
        int[] nums = new int[]{1, 2, 3, 4};
        int expected = -1;

        int actual = solution.dominantIndex(nums);

        assertEquals(expected, actual);
    }
}
