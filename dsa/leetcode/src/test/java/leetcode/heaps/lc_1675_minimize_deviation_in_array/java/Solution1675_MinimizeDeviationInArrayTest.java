package leetcode.heaps.lc_1675_minimize_deviation_in_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1675_MinimizeDeviationInArray}.
 * Problem: Minimize Deviation in Array - https://leetcode.com/problems/minimize-deviation-in-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1675_MinimizeDeviationInArrayTest {

    private final Solution1675_MinimizeDeviationInArray solution = new Solution1675_MinimizeDeviationInArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4]
        // Output: 1
        int[] nums = new int[]{1, 2, 3, 4};
        int expected = 1;

        int actual = solution.minimumDeviation(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [4,1,5,20,3]
        // Output: 3
        int[] nums = new int[]{4, 1, 5, 20, 3};
        int expected = 3;

        int actual = solution.minimumDeviation(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [2,10,8]
        // Output: 3
        int[] nums = new int[]{2, 10, 8};
        int expected = 3;

        int actual = solution.minimumDeviation(nums);

        assertEquals(expected, actual);
    }
}
