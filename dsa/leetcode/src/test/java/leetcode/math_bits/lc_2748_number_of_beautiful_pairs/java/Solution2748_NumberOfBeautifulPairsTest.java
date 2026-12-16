package leetcode.math_bits.lc_2748_number_of_beautiful_pairs.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2748_NumberOfBeautifulPairs}.
 * Problem: Number of Beautiful Pairs - https://leetcode.com/problems/number-of-beautiful-pairs/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2748_NumberOfBeautifulPairsTest {

    private final Solution2748_NumberOfBeautifulPairs solution = new Solution2748_NumberOfBeautifulPairs();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,5,1,4]
        // Output: 5
        int[] nums = new int[]{2, 5, 1, 4};
        int expected = 5;

        int actual = solution.countBeautifulPairs(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [11,21,12]
        // Output: 2
        int[] nums = new int[]{11, 21, 12};
        int expected = 2;

        int actual = solution.countBeautifulPairs(nums);

        assertEquals(expected, actual);
    }
}
