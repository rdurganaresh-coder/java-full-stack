package leetcode.arrays.lc_2855_minimum_right_shifts_to_sort_the_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2855_MinimumRightShiftsToSortTheArray}.
 * Problem: Minimum Right Shifts to Sort the Array - https://leetcode.com/problems/minimum-right-shifts-to-sort-the-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2855_MinimumRightShiftsToSortTheArrayTest {

    private final Solution2855_MinimumRightShiftsToSortTheArray solution = new Solution2855_MinimumRightShiftsToSortTheArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,4,5,1,2]
        // Output: 2
        List<Integer> nums = new ArrayList<>(List.of(3, 4, 5, 1, 2));
        int expected = 2;

        int actual = solution.minimumRightShifts(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,3,5]
        // Output: 0
        List<Integer> nums = new ArrayList<>(List.of(1, 3, 5));
        int expected = 0;

        int actual = solution.minimumRightShifts(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [2,1,4]
        // Output: -1
        List<Integer> nums = new ArrayList<>(List.of(2, 1, 4));
        int expected = -1;

        int actual = solution.minimumRightShifts(nums);

        assertEquals(expected, actual);
    }
}
