package leetcode.trees.lc_2977_minimum_cost_to_convert_string_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2977_MinimumCostToConvertStringIi_Approach3}.
 * Problem: Minimum Cost to Convert String II - https://leetcode.com/problems/minimum-cost-to-convert-string-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2977_MinimumCostToConvertStringIi_Approach3Test {

    private final Solution2977_MinimumCostToConvertStringIi_Approach3 solution = new Solution2977_MinimumCostToConvertStringIi_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  source = "abcd", target = "acbe", original = ["a","b","c","c","e","d"], changed = ["b","c","b","e","b","e"], cost = [2,5,5,1,2,20]
        // Output: 28
        String source = "abcd";
        String target = "acbe";
        String[] original = new String[]{"a", "b", "c", "c", "e", "d"};
        String[] changed = new String[]{"b", "c", "b", "e", "b", "e"};
        int[] cost = new int[]{2, 5, 5, 1, 2, 20};
        long expected = 28L;

        long actual = solution.minimumCost(source, target, original, changed, cost);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  source = "abcdefgh", target = "acdeeghh", original = ["bcd","fgh","thh"], changed = ["cde","thh","ghh"], cost = [1,3,5]
        // Output: 9
        String source = "abcdefgh";
        String target = "acdeeghh";
        String[] original = new String[]{"bcd", "fgh", "thh"};
        String[] changed = new String[]{"cde", "thh", "ghh"};
        int[] cost = new int[]{1, 3, 5};
        long expected = 9L;

        long actual = solution.minimumCost(source, target, original, changed, cost);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  source = "abcdefgh", target = "addddddd", original = ["bcd","defgh"], changed = ["ddd","ddddd"], cost = [100,1578]
        // Output: -1
        String source = "abcdefgh";
        String target = "addddddd";
        String[] original = new String[]{"bcd", "defgh"};
        String[] changed = new String[]{"ddd", "ddddd"};
        int[] cost = new int[]{100, 1578};
        long expected = -1L;

        long actual = solution.minimumCost(source, target, original, changed, cost);

        assertEquals(expected, actual);
    }
}
