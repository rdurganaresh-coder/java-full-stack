package leetcode.arrays.lc_3267_count_almost_equal_pairs_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3267_CountAlmostEqualPairsIi}.
 * Problem: Count Almost Equal Pairs II - https://leetcode.com/problems/count-almost-equal-pairs-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3267_CountAlmostEqualPairsIiTest {

    private final Solution3267_CountAlmostEqualPairsIi solution = new Solution3267_CountAlmostEqualPairsIi();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1023,2310,2130,213]
        // Output: 4
        int[] nums = new int[]{1023, 2310, 2130, 213};
        int expected = 4;

        int actual = solution.countPairs(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,10,100]
        // Output: 3
        int[] nums = new int[]{1, 10, 100};
        int expected = 3;

        int actual = solution.countPairs(nums);

        assertEquals(expected, actual);
    }
}
