package leetcode.dp.lc_0473_matchsticks_to_square.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0473_MatchsticksToSquare_Approach2}.
 * Problem: Matchsticks to Square - https://leetcode.com/problems/matchsticks-to-square/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0473_MatchsticksToSquare_Approach2Test {

    private final Solution0473_MatchsticksToSquare_Approach2 solution = new Solution0473_MatchsticksToSquare_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  matchsticks = [1,1,2,2,2]
        // Output: true
        int[] nums = new int[]{1, 1, 2, 2, 2};
        boolean expected = true;

        boolean actual = solution.makesquare(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  matchsticks = [3,3,3,3,4]
        // Output: false
        int[] nums = new int[]{3, 3, 3, 3, 4};
        boolean expected = false;

        boolean actual = solution.makesquare(nums);

        assertEquals(expected, actual);
    }
}
