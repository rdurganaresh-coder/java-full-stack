package leetcode.graphs.lc_2976_minimum_cost_to_convert_string_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2976_MinimumCostToConvertStringI_Approach1}.
 * Problem: Minimum Cost to Convert String I - https://leetcode.com/problems/minimum-cost-to-convert-string-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2976_MinimumCostToConvertStringI_Approach1Test {

    private final Solution2976_MinimumCostToConvertStringI_Approach1 solution = new Solution2976_MinimumCostToConvertStringI_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  source = "abcd", target = "acbe", original = ["a","b","c","c","e","d"], changed = ["b","c","b","e","b","e"], cost = [2,5,5,1,2,20]
        // Output: 28
        String source = "abcd";
        String target = "acbe";
        char[] original = new char[]{'a', 'b', 'c', 'c', 'e', 'd'};
        char[] changed = new char[]{'b', 'c', 'b', 'e', 'b', 'e'};
        int[] cost = new int[]{2, 5, 5, 1, 2, 20};
        long expected = 28L;

        long actual = solution.minimumCost(source, target, original, changed, cost);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  source = "aaaa", target = "bbbb", original = ["a","c"], changed = ["c","b"], cost = [1,2]
        // Output: 12
        String source = "aaaa";
        String target = "bbbb";
        char[] original = new char[]{'a', 'c'};
        char[] changed = new char[]{'c', 'b'};
        int[] cost = new int[]{1, 2};
        long expected = 12L;

        long actual = solution.minimumCost(source, target, original, changed, cost);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  source = "abcd", target = "abce", original = ["a"], changed = ["e"], cost = [10000]
        // Output: -1
        String source = "abcd";
        String target = "abce";
        char[] original = new char[]{'a'};
        char[] changed = new char[]{'e'};
        int[] cost = new int[]{10000};
        long expected = -1L;

        long actual = solution.minimumCost(source, target, original, changed, cost);

        assertEquals(expected, actual);
    }
}
