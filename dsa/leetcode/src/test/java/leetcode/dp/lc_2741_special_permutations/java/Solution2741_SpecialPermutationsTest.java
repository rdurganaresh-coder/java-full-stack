package leetcode.dp.lc_2741_special_permutations.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2741_SpecialPermutations}.
 * Problem: Special Permutations - https://leetcode.com/problems/special-permutations/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2741_SpecialPermutationsTest {

    private final Solution2741_SpecialPermutations solution = new Solution2741_SpecialPermutations();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,3,6]
        // Output: 2
        int[] nums = new int[]{2, 3, 6};
        int expected = 2;

        int actual = solution.specialPerm(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,4,3]
        // Output: 2
        int[] nums = new int[]{1, 4, 3};
        int expected = 2;

        int actual = solution.specialPerm(nums);

        assertEquals(expected, actual);
    }
}
