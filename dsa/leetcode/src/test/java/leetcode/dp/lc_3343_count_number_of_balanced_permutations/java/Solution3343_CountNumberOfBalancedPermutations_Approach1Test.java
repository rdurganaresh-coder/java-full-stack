package leetcode.dp.lc_3343_count_number_of_balanced_permutations.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3343_CountNumberOfBalancedPermutations_Approach1}.
 * Problem: Count Number of Balanced Permutations - https://leetcode.com/problems/count-number-of-balanced-permutations/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3343_CountNumberOfBalancedPermutations_Approach1Test {

    private final Solution3343_CountNumberOfBalancedPermutations_Approach1 solution = new Solution3343_CountNumberOfBalancedPermutations_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = "123"
        // Output: 2
        String num = "123";
        int expected = 2;

        int actual = solution.countBalancedPermutations(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = "112"
        // Output: 1
        String num = "112";
        int expected = 1;

        int actual = solution.countBalancedPermutations(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  num = "12345"
        // Output: 0
        String num = "12345";
        int expected = 0;

        int actual = solution.countBalancedPermutations(num);

        assertEquals(expected, actual);
    }
}
