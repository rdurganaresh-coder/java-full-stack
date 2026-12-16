package leetcode.two_pointers.lc_2122_recover_the_original_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2122_RecoverTheOriginalArray}.
 * Problem: Recover the Original Array - https://leetcode.com/problems/recover-the-original-array/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution2122_RecoverTheOriginalArrayTest {

    private final Solution2122_RecoverTheOriginalArray solution = new Solution2122_RecoverTheOriginalArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,10,6,4,8,12]
        // Output: [3,7,11]
        int[] nums = new int[]{2, 10, 6, 4, 8, 12};
        int[] expected = new int[]{3, 7, 11};

        int[] actual = solution.recoverArray(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,1,3,3]
        // Output: [2,2]
        int[] nums = new int[]{1, 1, 3, 3};
        int[] expected = new int[]{2, 2};

        int[] actual = solution.recoverArray(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [5,435]
        // Output: [220]
        int[] nums = new int[]{5, 435};
        int[] expected = new int[]{220};

        int[] actual = solution.recoverArray(nums);

        assertArrayEquals(expected, actual);
    }
}
