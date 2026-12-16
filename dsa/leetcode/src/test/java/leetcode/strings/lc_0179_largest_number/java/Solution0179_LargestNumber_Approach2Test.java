package leetcode.strings.lc_0179_largest_number.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0179_LargestNumber_Approach2}.
 * Problem: Largest Number - https://leetcode.com/problems/largest-number/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0179_LargestNumber_Approach2Test {

    private final Solution0179_LargestNumber_Approach2 solution = new Solution0179_LargestNumber_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [10,2]
        // Output: "210"
        int[] nums = new int[]{10, 2};
        String expected = "210";

        String actual = solution.largestNumber(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,30,34,5,9]
        // Output: "9534330"
        int[] nums = new int[]{3, 30, 34, 5, 9};
        String expected = "9534330";

        String actual = solution.largestNumber(nums);

        assertEquals(expected, actual);
    }
}
