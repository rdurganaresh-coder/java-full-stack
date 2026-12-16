package leetcode.math_bits.lc_2680_maximum_or.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2680_MaximumOr}.
 * Problem: Maximum OR - https://leetcode.com/problems/maximum-or/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2680_MaximumOrTest {

    private final Solution2680_MaximumOr solution = new Solution2680_MaximumOr();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [12,9], k = 1
        // Output: 30
        int[] nums = new int[]{12, 9};
        int k = 1;
        long expected = 30L;

        long actual = solution.maximumOr(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [8,1,2], k = 2
        // Output: 35
        int[] nums = new int[]{8, 1, 2};
        int k = 2;
        long expected = 35L;

        long actual = solution.maximumOr(nums, k);

        assertEquals(expected, actual);
    }
}
