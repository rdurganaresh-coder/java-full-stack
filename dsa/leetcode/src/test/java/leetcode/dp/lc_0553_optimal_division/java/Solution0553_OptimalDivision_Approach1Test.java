package leetcode.dp.lc_0553_optimal_division.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0553_OptimalDivision_Approach1}.
 * Problem: Optimal Division - https://leetcode.com/problems/optimal-division/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0553_OptimalDivision_Approach1Test {

    private final Solution0553_OptimalDivision_Approach1 solution = new Solution0553_OptimalDivision_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1000,100,10,2]
        // Output: "1000/(100/10/2)"
        int[] nums = new int[]{1000, 100, 10, 2};
        String expected = "1000/(100/10/2)";

        String actual = solution.optimalDivision(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,3,4]
        // Output: "2/(3/4)"
        int[] nums = new int[]{2, 3, 4};
        String expected = "2/(3/4)";

        String actual = solution.optimalDivision(nums);

        assertEquals(expected, actual);
    }
}
