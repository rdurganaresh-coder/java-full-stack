package leetcode.binary_search.lc_0268_missing_number.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0268_MissingNumber_Approach2}.
 * Problem: Missing Number - https://leetcode.com/problems/missing-number/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0268_MissingNumber_Approach2Test {

    private final Solution0268_MissingNumber_Approach2 solution = new Solution0268_MissingNumber_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,0,1]
        // Output: 2
        int[] nums = new int[]{3, 0, 1};
        int expected = 2;

        int actual = solution.missingNumber(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [0,1]
        // Output: 2
        int[] nums = new int[]{0, 1};
        int expected = 2;

        int actual = solution.missingNumber(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [9,6,4,2,3,5,7,0,1]
        // Output: 8
        int[] nums = new int[]{9, 6, 4, 2, 3, 5, 7, 0, 1};
        int expected = 8;

        int actual = solution.missingNumber(nums);

        assertEquals(expected, actual);
    }
}
