package leetcode.math_bits.lc_1432_max_difference_you_can_get_from_changing_an_integer.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach3}.
 * Problem: Max Difference You Can Get From Changing an Integer - https://leetcode.com/problems/max-difference-you-can-get-from-changing-an-integer/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach3Test {

    private final Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach3 solution = new Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = 555
        // Output: 888
        int num = 555;
        int expected = 888;

        int actual = solution.maxDiff(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = 9
        // Output: 8
        int num = 9;
        int expected = 8;

        int actual = solution.maxDiff(num);

        assertEquals(expected, actual);
    }
}
