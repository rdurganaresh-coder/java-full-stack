package leetcode.math_bits.lc_0775_global_and_local_inversions.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0775_GlobalAndLocalInversions}.
 * Problem: Global and Local Inversions - https://leetcode.com/problems/global-and-local-inversions/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0775_GlobalAndLocalInversionsTest {

    private final Solution0775_GlobalAndLocalInversions solution = new Solution0775_GlobalAndLocalInversions();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,0,2]
        // Output: true
        int[] nums = new int[]{1, 0, 2};
        boolean expected = true;

        boolean actual = solution.isIdealPermutation(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,0]
        // Output: false
        int[] nums = new int[]{1, 2, 0};
        boolean expected = false;

        boolean actual = solution.isIdealPermutation(nums);

        assertEquals(expected, actual);
    }
}
