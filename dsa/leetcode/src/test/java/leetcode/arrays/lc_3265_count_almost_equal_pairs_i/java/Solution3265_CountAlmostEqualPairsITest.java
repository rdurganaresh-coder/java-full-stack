package leetcode.arrays.lc_3265_count_almost_equal_pairs_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3265_CountAlmostEqualPairsI}.
 * Problem: Count Almost Equal Pairs I - https://leetcode.com/problems/count-almost-equal-pairs-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3265_CountAlmostEqualPairsITest {

    private final Solution3265_CountAlmostEqualPairsI solution = new Solution3265_CountAlmostEqualPairsI();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,12,30,17,21]
        // Output: 2
        int[] nums = new int[]{3, 12, 30, 17, 21};
        int expected = 2;

        int actual = solution.countPairs(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,1,1,1,1]
        // Output: 10
        int[] nums = new int[]{1, 1, 1, 1, 1};
        int expected = 10;

        int actual = solution.countPairs(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [123,231]
        // Output: 0
        int[] nums = new int[]{123, 231};
        int expected = 0;

        int actual = solution.countPairs(nums);

        assertEquals(expected, actual);
    }
}
