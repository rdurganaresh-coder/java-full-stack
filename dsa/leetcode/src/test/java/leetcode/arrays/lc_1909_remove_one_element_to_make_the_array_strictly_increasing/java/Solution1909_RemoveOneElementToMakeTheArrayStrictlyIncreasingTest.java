package leetcode.arrays.lc_1909_remove_one_element_to_make_the_array_strictly_increasing.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1909_RemoveOneElementToMakeTheArrayStrictlyIncreasing}.
 * Problem: Remove One Element to Make the Array Strictly Increasing - https://leetcode.com/problems/remove-one-element-to-make-the-array-strictly-increasing/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1909_RemoveOneElementToMakeTheArrayStrictlyIncreasingTest {

    private final Solution1909_RemoveOneElementToMakeTheArrayStrictlyIncreasing solution = new Solution1909_RemoveOneElementToMakeTheArrayStrictlyIncreasing();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,10,5,7]
        // Output: true
        int[] nums = new int[]{1, 2, 10, 5, 7};
        boolean expected = true;

        boolean actual = solution.canBeIncreasing(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,3,1,2]
        // Output: false
        int[] nums = new int[]{2, 3, 1, 2};
        boolean expected = false;

        boolean actual = solution.canBeIncreasing(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,1,1]
        // Output: false
        int[] nums = new int[]{1, 1, 1};
        boolean expected = false;

        boolean actual = solution.canBeIncreasing(nums);

        assertEquals(expected, actual);
    }
}
