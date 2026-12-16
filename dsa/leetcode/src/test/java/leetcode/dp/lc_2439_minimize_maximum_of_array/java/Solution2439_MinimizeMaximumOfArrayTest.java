package leetcode.dp.lc_2439_minimize_maximum_of_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2439_MinimizeMaximumOfArray}.
 * Problem: Minimize Maximum of Array - https://leetcode.com/problems/minimize-maximum-of-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2439_MinimizeMaximumOfArrayTest {

    private final Solution2439_MinimizeMaximumOfArray solution = new Solution2439_MinimizeMaximumOfArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,7,1,6]
        // Output: 5
        int[] nums = new int[]{3, 7, 1, 6};
        int expected = 5;

        int actual = solution.minimizeArrayValue(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [10,1]
        // Output: 10
        int[] nums = new int[]{10, 1};
        int expected = 10;

        int actual = solution.minimizeArrayValue(nums);

        assertEquals(expected, actual);
    }
}
