package leetcode.dp.lc_3213_construct_string_with_minimum_cost.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3213_ConstructStringWithMinimumCost}.
 * Problem: Construct String with Minimum Cost - https://leetcode.com/problems/construct-string-with-minimum-cost/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3213_ConstructStringWithMinimumCostTest {

    private final Solution3213_ConstructStringWithMinimumCost solution = new Solution3213_ConstructStringWithMinimumCost();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  target = "abcdef", words = ["abdef","abc","d","def","ef"], costs = [100,1,1,10,5]
        // Output: 7
        String target = "abcdef";
        String[] words = new String[]{"abdef", "abc", "d", "def", "ef"};
        int[] costs = new int[]{100, 1, 1, 10, 5};
        int expected = 7;

        int actual = solution.minimumCost(target, words, costs);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  target = "aaaa", words = ["z","zz","zzz"], costs = [1,10,100]
        // Output: -1
        String target = "aaaa";
        String[] words = new String[]{"z", "zz", "zzz"};
        int[] costs = new int[]{1, 10, 100};
        int expected = -1;

        int actual = solution.minimumCost(target, words, costs);

        assertEquals(expected, actual);
    }
}
